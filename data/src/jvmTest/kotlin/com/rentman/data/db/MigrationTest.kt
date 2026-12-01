package com.rentman.data.db

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import androidx.sqlite.execSQL
import com.rentman.data.address.RoomAddressRepository
import com.rentman.data.settings.RoomSettingsRepository
import com.rentman.domain.Outcome
import com.rentman.domain.messages.MessageKind
import com.rentman.domain.money.Paise
import com.rentman.domain.settings.AppSettings
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.io.File
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Instant

/** A phone with data from an older version opens the current one with nothing lost. The old database is built from its exported schema. */
class MigrationTest {
    private val file = File.createTempFile("rentman-v1", ".db").apply { delete() }

    @AfterTest
    fun deleteFile() {
        file.delete()
    }

    /** Every table, index and Room's own row of [version], exactly as Room made them, plus [rows]. */
    private fun oldDatabase(version: Int, vararg rows: String) {
        val schema = Json.parseToJsonElement(File("schemas/com.rentman.data.db.AppDatabase/$version.json").readText()).jsonObject["database"]!!.jsonObject
        val statements = schema["entities"]!!.jsonArray.flatMap { entity ->
            val table = entity.jsonObject["tableName"]!!.jsonPrimitive.content
            val indices = entity.jsonObject["indices"]?.jsonArray.orEmpty().map { it.jsonObject["createSql"]!!.jsonPrimitive.content }
            (listOf(entity.jsonObject["createSql"]!!.jsonPrimitive.content) + indices).map { it.replace("\${TABLE_NAME}", table) }
        } + schema["setupQueries"]!!.jsonArray.map { it.jsonPrimitive.content } + listOf("PRAGMA user_version = $version") + rows
        val connection = BundledSQLiteDriver().open(file.path)
        statements.forEach(connection::execSQL)
        connection.close()
    }

    private fun current() = Room.databaseBuilder<AppDatabase>(file.path).setDriver(BundledSQLiteDriver()).addMigrations(Migration1To2, Migration2To3).build()

    @Test
    fun settingsAndAddressesSurviveAndTheMessagesStartAsOurs() = runTest {
        oldDatabase(
            1,
            "INSERT INTO app_settings (id, globalRatePaise, reminderMinuteOfDay, reminderRepeatDays, lastBackupAt) VALUES (1, 900, 600, 2, 1700000000000)",
            "INSERT INTO address (id, name, archived, createdAt) VALUES (1, '12 A', 0, 1700000000000)",
        )
        val database = current()

        val settings = RoomSettingsRepository(database.settingsDao())
        assertEquals(
            Outcome.Success(AppSettings(Paise(900), 600, 2, Instant.fromEpochMilliseconds(1_700_000_000_000))),
            settings.observe().first(),
        )
        assertEquals(listOf("12 A"), (RoomAddressRepository(database.addressDao(), kotlin.time.Clock.System).observeAll().first() as Outcome.Success).value.map { it.name })

        // The new columns work: the landlord's own wording is stored and read back.
        settings.save(AppSettings().withMessage(MessageKind.Bill, "Namaste {first_name}"))
        assertEquals("Namaste {first_name}", (settings.observe().first() as Outcome.Success).value.billMessage)
        database.close()
    }

    @Test
    fun aRentersChargesSurviveVersionThreeAndAreNotPaidDirectly() = runTest {
        oldDatabase(
            2,
            "INSERT INTO address (id, name, archived, createdAt) VALUES (1, '12 A', 0, 1700000000000)",
            "INSERT INTO renter (id, addressId, unit, name, phone, monthlyRentPaise, dueDay, agreementStart, raisePercent, raiseEveryMonths, " +
                "billsElectricity, firstBillMonth, active, createdAt) VALUES (1, 1, 'G1', 'Ravi', '919876543210', 750000, 5, 20454, 10, 12, 0, 202611, 1, 1700000000000)",
            "INSERT INTO fixed_charge (id, renterId, label, amountPaise, active) VALUES (1, 1, 'Water', 20000, 1)",
        )
        val database = current()

        val charges = database.renterDao().observeAll().first().single().charges
        assertEquals(listOf(FixedChargeEntity(1, 1, "Water", 20_000, active = true, paidDirectly = false)), charges)
        database.close()
    }
}

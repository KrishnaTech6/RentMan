# Graph Report - RentMan  (2026-12-01)

## Corpus Check
- 308 files · ~151,511 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 16 file(s) not represented in the graph (top: .xml 9, .properties 3, (none) 1)

## Summary
- 4091 nodes · 13082 edges · 186 communities (85 shown, 101 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 671 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b59d0eb6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- FixedChargeId
- RecordPaymentScreen.kt
- Screen Test Helpers
- AddRenterViewModelTest
- RenterLeavingUseCasesTest
- AddressPickerViewModelTest
- .useCase
- BillId
- Create Bill Screen
- Rent Increase and Billing Month
- .viewModel
- Add Renter Screen
- RoomRentIncreaseRepositoryTest
- Home Screen
- .viewModel
- RecordPaymentUseCaseTest
- .encode
- MainViewController
- MessageEditViewModelTest
- BuildBillUseCaseTest
- PaymentFormTest.kt
- BillingMonth
- CreateBillViewModelTest.kt
- .viewModel
- BackupDao
- SettingsScreen.kt
- RenterDetailScreen.kt
- AppSettings
- Modules.kt
- RentChangeEntity
- getvalue
- AddressPickerScreen.kt
- FakeRenterRepository
- KeychainTokenStore.kt
- base
- MoneyInput
- .pending
- MeterPhotos.ios.kt
- .plan
- .plan
- HomeIntent
- RecordPaymentViewModelTest
- res
- MonthDetailScreen.kt
- FakeRenterRepository
- AddRenterViewModelTest.kt
- MeterPhotoFiles
- GoogleDriveRepositoryTest
- CropRect
- MeterPhotoFiles.kt
- IosReminderScheduler.kt
- SaveRenterUseCaseTest
- BackupFiles.ios.kt
- DriveSignIn.ios.kt
- DomainError
- RenterId
- ReminderSyncTest
- BillLineEntity
- MeterReadingParserTest
- .summary
- ReminderScheduler
- IosMeterPhotoFiles
- MeterPhotos.kt
- RoomBillRepositoryTest
- CreateBillUseCase
- ComposeView
- MviViewModel base class (toState, Eagerly)
- MviViewModel
- Outcome
- .renter
- bill table
- MessageEditScreen.kt
- ReminderNotifications.kt
- RenterEntity
- Modules.kt
- MeterCropper.kt
- BackupCodec.kt
- PaymentEntity
- HomeViewModel
- ReminderActionReceiver.kt
- Pending / balance derivation (PendingCalculator)
- AppDispatchers
- sampleBackup
- rent_change table
- MessageKind
- PhotoFilesTest.kt
- .of
- SettingsIntent
- RoomPaymentRepositoryTest
- DriveBackupScreen.kt
- BillingMonthTest
- MeterPhotoStore
- FakeBillRepository
- DriveBackupViewModelTest.kt
- DriveSignIn
- ARCHITECTURE.md (engineering contract)
- .months
- RemoveBillUseCaseTest
- DriveUseCasesTest
- Address (glossary term)
- GoogleDriveRepository
- AddressEntity
- MeterTextTest
- MonthsViewModelTest
- GoogleAuth.kt
- Pending (glossary term)
- GoogleDriveRepositoryTest.kt
- BackupFiles
- .settingsAndAddressesSurviveAndTheMessagesStartAsOurs
- Bill line (glossary term)
- DataModule.kt
- .normalize
- RentManApplication.kt
- Reminder mute (remindersMutedMonth)
- Backup file JSON and restore transaction (BackupCodec)
- UpdateRenterUseCase
- Non-negotiable rules
- ReminderNotifications.kt
- GoldenBackups.kt
- ADR 0004 Settings in the database, not DataStore
- Meter reset (glossary term)
- AppSettingsEntity
- Build and test commands
- KMP structure with AGP 9
- AppDatabase
- Own rate or global rate choice
- New address add field
- WhatsApp message preview
- Do next to-do cards
- Raise rent card
- Status pill
- Full amount or part payment
- Send receipt on WhatsApp
- Meter photo proof
- Reading calculation (1325 - 1240 = 85 units x rate)
- History ledger rows
- Settings design
- Backup and restore controls
- ADR 0005 Navigation as one-shot SharedFlow events
- .useCase
- DriveBackupWorker.kt
- .invoke
- MonthsViewModel
- AppNavigation.kt
- RenterMonthTest
- FakeAddressRepository
- Migrations.kt
- CurrencyFormat.ios.kt
- RenterDetailViewModelTest.kt
- BillMapperTest
- Corner
- FakeBillRepository
- Paise
- DriveBackupViewModel
- CreateBillViewModel
- PlayServicesAuth
- RoomAddressRepositoryTest
- MeterReadingParser
- .text
- BackupUseCasesTest
- MeterPhotoSamples.kt
- FakeSettingsRepository
- clockDigits
- CurrencyFormat.android.kt
- StatusPill.kt
- ReminderNotificationDelegate.kt
- AndroidMeterPhotoStore
- FormatRupeesTest.kt
- SaveSettingsUseCaseTest
- ViewControllers.ios.kt
- FakeAddressRepository
- MVI unidirectional pattern
- PaiseTest.kt

## God Nodes (most connected - your core abstractions)
1. `Outcome` - 305 edges
2. `RenterId` - 235 edges
3. `Paise` - 229 edges
4. `DomainError` - 177 edges
5. `BillingMonth` - 137 edges
6. `Payment` - 84 edges
7. `Renter` - 79 edges
8. `RenterSummary` - 72 edges
9. `FakeRenterRepository` - 71 edges
10. `AppSettings` - 70 edges

## Surprising Connections (you probably didn't know these)
- `Money history is immutable` --semantically_similar_to--> `Bill snapshot principle (no recompute from current settings)`  [INFERRED] [semantically similar]
  DATABASE.md → docs/adr/0002-bills-are-immutable-snapshots.md
- `toDomain()` --calls--> `AddressId`  [EXTRACTED]
  data/src/commonMain/kotlin/com/rentman/data/address/RoomAddressRepository.kt → domain/src/commonMain/kotlin/com/rentman/domain/tenancy/Address.kt
- `Error` --references--> `DomainError`  [EXTRACTED]
  sharedUI/src/commonMain/kotlin/com/rentman/sharedui/feature/address/AddressPickerContract.kt → domain/src/commonMain/kotlin/com/rentman/domain/Outcome.kt
- `Error` --references--> `DomainError`  [EXTRACTED]
  sharedUI/src/commonMain/kotlin/com/rentman/sharedui/feature/bill/CreateBillContract.kt → domain/src/commonMain/kotlin/com/rentman/domain/Outcome.kt
- `Error` --references--> `DomainError`  [EXTRACTED]
  sharedUI/src/commonMain/kotlin/com/rentman/sharedui/feature/drive/DriveBackupContract.kt → domain/src/commonMain/kotlin/com/rentman/domain/Outcome.kt

## Import Cycles
- None detected.

## Hyperedges (group relationships)
- **Bill immutability with the remove-and-remake exception** — docs_adr_0002_bills_are_immutable_snapshots, docs_adr_0009_a_wrong_bill_is_removed_and_made_again, database_bill_table, plan_remove_wrong_bill_feature, database_money_history_immutable [EXTRACTED 1.00]
- **MVI screen contract: UiState, NavEvent and MviViewModel** — architecture_mviviewmodel, architecture_uistate, architecture_navevent, architecture_dumb_ui [EXTRACTED 1.00]
- **Pending is derived from bill lines and payments, never stored** — database_pending_calculation, database_bill_line_table, database_payment_table, database_derived_not_stored, glossary_pending [EXTRACTED 1.00]

## Communities (186 total, 101 thin omitted)

### Community 0 - "FixedChargeId"
Cohesion: 0.11
Nodes (14): toDomain(), RenterMapperTest, FixedCharge, FixedChargeId, BillStep, Reading, Review, Content (+6 more)

### Community 1 - "RecordPaymentScreen.kt"
Cohesion: 0.09
Nodes (9): PaymentField, Amount, Date, Note, DateStepper(), problemText(), RecordPaymentRoute(), RecordPaymentScreen() (+1 more)

### Community 2 - "Screen Test Helpers"
Cohesion: 0.12
Nodes (14): toDomain(), Bill, BillLine, BillLineKind, Adjustment, Electricity, FixedCharge, PaidDirectly (+6 more)

### Community 3 - "AddRenterViewModelTest"
Cohesion: 0.09
Nodes (19): BuildFixedChargeUseCase, BuildFixedChargeUseCaseTest, AddCharge, AddRenterIntent, AskToRaiseChanged, Back, BillsElectricityChanged, ChargeAmountChanged (+11 more)

### Community 5 - "AddressPickerViewModelTest"
Cohesion: 0.06
Nodes (18): RoomRenterRepositoryTest, Address, AddressId, AddAddressUseCaseTest, Add, AddressPickerIntent, AddressPickerNavEvent, AddressPickerUiState (+10 more)

### Community 8 - "Create Bill Screen"
Cohesion: 0.07
Nodes (15): BillCard(), CreateBillRoute(), CreateBillScreen(), LineRow(), Math(), MeterPhotoRow(), MeterReplaced(), PaidDirectlyFields() (+7 more)

### Community 9 - "Rent Increase and Billing Month"
Cohesion: 0.09
Nodes (12): toDomain(), RoomRentIncreaseRepository, RentChangeMapperTest, ApplyRentIncreaseUseCase, PostponeRentIncreaseUseCase, RentChange, RentChangeId, RentIncreaseRepository (+4 more)

### Community 10 - ".viewModel"
Cohesion: 0.10
Nodes (16): Back, Edit, MarkLeft, MoveBack, OfBill, OfPayment, RecordPayment, RemoveBill (+8 more)

### Community 11 - "Add Renter Screen"
Cohesion: 0.04
Nodes (21): Divider(), Section(), SegmentButton(), Segmented(), StepButton(), TextRow(), NameChanged, Save (+13 more)

### Community 13 - "Home Screen"
Cohesion: 0.06
Nodes (17): formatRupees(), message(), messageResource(), amountStyle(), BillTodoCard(), Centered(), Chip(), ContentBody() (+9 more)

### Community 14 - ".viewModel"
Cohesion: 0.20
Nodes (6): RateChanged, RepeatChanged, RestoreFrom, TimeStepped, FakeSettingsRepository, SettingsViewModelTest

### Community 16 - ".encode"
Cohesion: 0.25
Nodes (3): RoomPaymentRepository, RoomBackupRepositoryTest, Clock

### Community 18 - "MessageEditViewModelTest"
Cohesion: 0.16
Nodes (8): Back, InsertVariable, MessageEditIntent, Retry, Save, TextChanged, UseOurWording, MessageEditViewModelTest

### Community 19 - "BuildBillUseCaseTest"
Cohesion: 0.11
Nodes (4): BillMessage, BuildBillUseCase, BillMessageTest, BuildBillUseCaseTest

### Community 21 - "BillingMonth"
Cohesion: 0.06
Nodes (11): BillingMonth, UnbilledMonths, UnbilledMonth, CreateBill, Reminder, RentPending, remindersMutedFor(), RentHistory (+3 more)

### Community 22 - "CreateBillViewModelTest.kt"
Cohesion: 0.11
Nodes (7): MessageKind, Bill, MonthReview, PaymentReceived, ObserveMessageUseCase, fold(), flatMapFirst()

### Community 23 - ".viewModel"
Cohesion: 0.11
Nodes (14): Back, ChangeReading, ClearMeterPhoto, CreateBillIntent, MeterReplacedChanged, MeterScanned, NewMeterStartChanged, PaidDirectlyChanged (+6 more)

### Community 25 - "SettingsScreen.kt"
Cohesion: 0.06
Nodes (5): BackedUpPreview(), rateProblem(), repeatLabel(), SettingsRoute(), SettingsScreen()

### Community 26 - "RenterDetailScreen.kt"
Cohesion: 0.08
Nodes (14): LedgerEntry, BalanceText(), BalanceCard(), BillRow(), Body(), EntryAction, EntryCard(), entryKey() (+6 more)

### Community 28 - "Modules.kt"
Cohesion: 0.07
Nodes (18): BackupExport, BackupRepository, BackupStatus, ExportBackupUseCase, MarkBackedUpUseCase, ObserveBackupStatusUseCase, RestoreBackupUseCase, UndoRestoreUseCase (+10 more)

### Community 30 - "RentChangeEntity"
Cohesion: 0.20
Nodes (3): RentChangeDao, RentChangeEntity, toEntity()

### Community 31 - "getvalue"
Cohesion: 0.04
Nodes (12): readText(), rememberBackupFiles(), findActivity(), notificationsAllowed(), openNotificationSettings(), rememberNotificationPermission(), AskForNotificationsOnce(), NotificationPermission (+4 more)

### Community 32 - "AddressPickerScreen.kt"
Cohesion: 0.14
Nodes (7): AddressPickerRoute(), AddressPickerScreen(), AddressRow(), ContentBody(), ContentPreview(), NewAddress(), RadioDot()

### Community 34 - "FakeRenterRepository"
Cohesion: 0.17
Nodes (3): RaiseRent, HomeViewModelTest, FakeRenterRepository

### Community 36 - "base"
Cohesion: 0.06
Nodes (32): ENABLE_USER_SCRIPT_SANDBOXING, EXCLUDED_ARCHS[sdk=iphonesimulator*], FRAMEWORK_SEARCH_PATHS, OTHER_LDFLAGS, PRODUCT_BUNDLE_IDENTIFIER, SWIFT_VERSION, iOS, path (+24 more)

### Community 37 - "MoneyInput"
Cohesion: 0.19
Nodes (3): MoneyInput, toForm(), MoneyInputTest

### Community 39 - "MeterPhotos.ios.kt"
Cohesion: 0.14
Nodes (6): PhotoItem, PhotoPickerDelegate, PreviewSource, rememberPhotoImage(), rememberPhotoOpener(), rememberPhotoSource()

### Community 41 - ".plan"
Cohesion: 0.21
Nodes (3): ReminderPlan, ReminderPlanner, FakeReminderScheduler

### Community 42 - "HomeIntent"
Cohesion: 0.22
Nodes (11): AddRenter, HomeIntent, HomeNavEvent, NotNow, OpenAddRenter, OpenMonths, OpenRenter, OpenSettings (+3 more)

### Community 43 - "RecordPaymentViewModelTest"
Cohesion: 0.14
Nodes (11): AmountChanged, Back, DayStepped, ModeChanged, NoteChanged, RecordPaymentIntent, Retry, Save (+3 more)

### Community 44 - "res"
Cohesion: 0.07
Nodes (8): label(), shortLabel(), shortName(), kindLabel(), modeLabel(), timeLabel(), ReminderText, text()

### Community 45 - "MonthDetailScreen.kt"
Cohesion: 0.08
Nodes (15): AmountText(), CenteredMessage(), ErrorMessage(), LegendRow(), MonthBar(), MonthCard(), CashInRow(), ContentPreview() (+7 more)

### Community 46 - "FakeRenterRepository"
Cohesion: 0.29
Nodes (3): ObserveHomeUseCaseTest, FakePaymentRepository, FakeRenterRepository

### Community 48 - "MeterPhotoFiles"
Cohesion: 0.19
Nodes (5): MeterPhotoFiles, rememberPhotoFiles(), rememberPhotoImage(), rememberPhotoOpener(), rememberPhotoSource()

### Community 49 - "GoogleDriveRepositoryTest"
Cohesion: 0.16
Nodes (7): FakeGoogle, GoogleDriveRepositoryTest, Item, MemoryLog, MemoryTokens, Photos, Backup to the landlord's own Google Drive

### Community 56 - "DomainError"
Cohesion: 0.05
Nodes (43): BillField, NewMeterStart, PaidDirectly, Reading, BackupFromNewerVersion, BillExists, BillNotRemovable, BlankName (+35 more)

### Community 57 - "RenterId"
Cohesion: 0.10
Nodes (5): PaymentMapperTest, RenterId, FakeBillRepository, ObserveBillContextUseCaseTest, MuteRemindersUseCaseTest

### Community 59 - "BillLineEntity"
Cohesion: 0.18
Nodes (5): toEntity(), BillDao, BillEntity, BillLineEntity, BillWithLines

### Community 62 - "ReminderScheduler"
Cohesion: 0.21
Nodes (6): ReminderScheduler, ReminderSync, startRentManKoin(), AndroidReminderScheduler, sharedModules(), startRentManKoin()

### Community 64 - "MeterPhotos.kt"
Cohesion: 0.18
Nodes (12): PhotoFiles, PhotoOpener, PhotoSource, readWithin(), rememberPhotoFiles(), rememberPhotoImage(), rememberPhotoOpener(), rememberPhotoSource() (+4 more)

### Community 67 - "ComposeView"
Cohesion: 0.14
Nodes (7): ComposeView, ContentView, .body, iOSApp, .body, sharedUI, SwiftUI

### Community 68 - "MviViewModel base class (toState, Eagerly)"
Cohesion: 0.22
Nodes (11): Data layer (:data, Room 3), Domain layer (:domain), Koin dependency injection, AGP 9 KMP module structure (androidApp, iosApp, sharedUI, data, domain), MviViewModel base class (toState, Eagerly), Navigation 3 (NavKey, NavDisplay), Outcome<T> errors as values, safeFlow / safeCall single catch (+3 more)

### Community 69 - "MviViewModel"
Cohesion: 0.07
Nodes (21): RenterField, Address, Charge, DueDay, Name, OwnRate, PaidDirectly, Phone (+13 more)

### Community 70 - "Outcome"
Cohesion: 0.05
Nodes (12): toDomain(), RoomBackupRepository, safeCall(), safeFlow(), toDomain(), toEntity(), Outcome, PaymentId (+4 more)

### Community 72 - "bill table"
Cohesion: 0.13
Nodes (13): Platform gateways and UI-only expect/actual (photo, backup files), address table, bill table, fixed_charge table, Ledger (bills and payments merged), payment table (voidable), renter table, ADR 0002: Bills are immutable snapshots made of lines (+5 more)

### Community 73 - "MessageEditScreen.kt"
Cohesion: 0.14
Nodes (8): ScreenTopBar(), Editor(), Label(), MessageEditRoute(), MessageEditScreen(), MessageField(), UnknownVariablePreview(), VariableChip()

### Community 75 - "RenterEntity"
Cohesion: 0.12
Nodes (6): FixedChargeEntity, RenterWithCharges, InsertedRenter, RenterDao, RenterEntity, toEntity()

### Community 76 - "Modules.kt"
Cohesion: 0.10
Nodes (27): BillRepository, ObserveBillContextUseCase, ObserveBillTodosUseCase, ObserveHomeUseCase, MonthsInput, ObserveMonthDetailUseCase, observeMonthsInput(), ObserveMonthsUseCase (+19 more)

### Community 77 - "MeterCropper.kt"
Cohesion: 0.04
Nodes (13): MainActivity, App(), ActionButton(), TextAction(), CropArea(), LightButton(), MeterCropper(), MeterPhotoThumbnail() (+5 more)

### Community 78 - "BackupCodec.kt"
Cohesion: 0.18
Nodes (3): BackupCodec, BackupFile, GoldenBackupTest

### Community 79 - "PaymentEntity"
Cohesion: 0.21
Nodes (3): PaymentDao, PaymentEntity, toEntity()

### Community 82 - "Pending / balance derivation (PendingCalculator)"
Cohesion: 0.15
Nodes (11): Paise value class (money as Long), bill_line table, Pending / balance derivation (PendingCalculator), Renter status derivation (No bill, Paid, Late, Part paid, Unpaid), Due day (glossary term), Late (glossary term), Not due yet (glossary term), Part paid and Unpaid statuses (glossary terms) (+3 more)

### Community 85 - "rent_change table"
Cohesion: 0.50
Nodes (4): rent_change table, Remade bill uses rent of its own month (RentHistory.rentFor), Rent increase (glossary term), Rent increase feature (Raise rent card, Undo)

### Community 86 - "MessageKind"
Cohesion: 0.07
Nodes (23): MonthReviewMessage, MonthDetail, MessageTemplate, MonthReviewMessageTest, MessageTemplateTest, Close, Content, Error (+15 more)

### Community 89 - "SettingsIntent"
Cohesion: 0.09
Nodes (22): SettingsForm, Back, BackupMessage, Restored, RestoreUndone, ShareFailed, BackUpNow, BackupShared (+14 more)

### Community 91 - "DriveBackupScreen.kt"
Cohesion: 0.08
Nodes (7): ActionRow(), Body(), ConnectedPreview(), DisconnectRow(), DriveBackupRoute(), DriveBackupScreen(), text()

### Community 92 - "BillingMonthTest"
Cohesion: 0.08
Nodes (5): SafeTest, MeterPhotoName, BillingMonthTest, MeterPhotoNameTest, FlatMapFirstTest

### Community 93 - "MeterPhotoStore"
Cohesion: 0.06
Nodes (6): DriveStatus, MeterPhotoStore, FakeDriveBackupRepository, FakeMeterPhotoStore, FakeDriveBackupRepository, NoPhotos

### Community 95 - "DriveBackupViewModelTest.kt"
Cohesion: 0.10
Nodes (9): AutoBackUpToDriveUseCase, BackUpToDriveUseCase, ConnectDriveUseCase, DisconnectDriveUseCase, DriveBackupRepository, DriveBackupStatus, GetDriveStatusUseCase, RestoreFromDriveUseCase (+1 more)

### Community 96 - "DriveSignIn"
Cohesion: 0.24
Nodes (5): Code, DriveSignIn, Granted, rememberDriveSignIn(), rememberDriveSignIn()

### Community 97 - "ARCHITECTURE.md (engineering contract)"
Cohesion: 0.36
Nodes (7): ARCHITECTURE.md (engineering contract), Workflow for every change (ponytail, review, graphify), DATABASE.md (schema v1), Home design, GLOSSARY.md (ubiquitous language), PLAN.md (product plan), Claude Design mockup (design/project)

### Community 101 - "Address (glossary term)"
Cohesion: 0.29
Nodes (8): Add renter design, Address picker design, Address filter chips, Address (glossary term), Left renter (glossary term), Renter (glossary term), Unit (glossary term), Renter edit and mark left feature

### Community 102 - "GoogleDriveRepository"
Cohesion: 0.19
Nodes (3): DriveFile, FileList, GoogleDriveRepository

### Community 104 - "MeterTextTest"
Cohesion: 0.21
Nodes (12): SuggestMeterReadingUseCase, around(), digitRows(), digitsOf(), findMeters(), fit(), MeterSpot, readingLines() (+4 more)

### Community 106 - "GoogleAuth.kt"
Cohesion: 0.10
Nodes (5): GoogleAuth, RefreshTokenAuth, TokenReply, TokenStore, UploadLog

### Community 107 - "Pending (glossary term)"
Cohesion: 0.17
Nodes (12): Unbilled months derivation, Record payment design, Renter ledger design, ADR 0001 Pending is computed, never stored, ADR 0008 The landlord creates every bill, Paid ahead (glossary term), Payment (glossary term), Pending (glossary term) (+4 more)

### Community 108 - "GoogleDriveRepositoryTest.kt"
Cohesion: 0.09
Nodes (3): DefaultsUploadLog, iosDataModule(), GoogleClient

### Community 109 - "BackupFiles"
Cohesion: 0.43
Nodes (3): BackupFiles, rememberBackupFiles(), rememberBackupFiles()

### Community 111 - "Bill line (glossary term)"
Cohesion: 0.40
Nodes (6): Fixed monthly charges list, Bill preview design, Meter reading design, Bill (glossary term), Bill line (glossary term), Fixed charge (glossary term)

### Community 112 - "DataModule.kt"
Cohesion: 0.22
Nodes (6): RoomAddressRepository, dataModule(), AppDispatchers, AppDatabase, RoomRenterRepository, RoomSettingsRepository

### Community 115 - "Reminder mute (remindersMutedMonth)"
Cohesion: 0.50
Nodes (5): ReminderSync and ReminderScheduler (resync, not timer), Reminder mute (remindersMutedMonth), Stop this month button, Reminder mute (glossary term), Reminders feature (ReminderPlanner, WorkManager, UNUserNotificationCenter)

### Community 116 - "Backup file JSON and restore transaction (BackupCodec)"
Cohesion: 0.40
Nodes (5): app_settings table (single row), Backup file JSON and restore transaction (BackupCodec), backup_snapshot table, Schema changes: version 1 frozen from first real install, Backup and restore feature (share sheet, Undo last restore)

### Community 148 - "MonthsViewModel"
Cohesion: 0.15
Nodes (12): Back, Close, Content, Error, Loading, MonthsIntent, MonthsNavEvent, MonthsUiState (+4 more)

### Community 149 - "AppNavigation.kt"
Cohesion: 0.16
Nodes (15): AppNavigation(), Navigator, AddRenterKey, AddressPickerKey, CreateBillKey, DriveKey, EditRenterKey, HomeKey (+7 more)

### Community 155 - "RenterDetailViewModelTest.kt"
Cohesion: 0.11
Nodes (13): isNewestOf(), RemoveBillUseCase, RestoreBillUseCase, RemovePaymentUseCase, RestorePaymentUseCase, MuteRemindersUseCase, MoveRenterBackUseCase, Close (+5 more)

### Community 157 - "Corner"
Cohesion: 0.13
Nodes (9): Corner, BottomLeft, BottomRight, TopLeft, TopRight, PixelBox, Edge, Grab (+1 more)

### Community 159 - "Paise"
Cohesion: 0.05
Nodes (30): toDomain(), BillCalculator, BillTodo, HomeSnapshot, Lists, RenterRow, BillContext, MonthSummary (+22 more)

### Community 160 - "DriveBackupViewModel"
Cohesion: 0.08
Nodes (24): Back, BackUpNow, Close, Content, Disconnect, DriveBackupIntent, DriveBackupNavEvent, DriveBackupUiState (+16 more)

### Community 161 - "CreateBillViewModel"
Cohesion: 0.25
Nodes (4): Close, CreateBillNavEvent, Saved, CreateBillViewModel

### Community 162 - "PlayServicesAuth"
Cohesion: 0.11
Nodes (5): androidDataModule(), PlayServicesAuth, PreferencesUploadLog, NotConnected, rememberDriveSignIn()

### Community 164 - "MeterReadingParser"
Cohesion: 0.20
Nodes (4): Candidate, MeterReadingParser, MeterSuggestion, SuggestMeterReadingUseCaseTest

### Community 173 - "FakeSettingsRepository"
Cohesion: 0.21
Nodes (4): SaveMessageUseCase, FakeSettingsRepository, MessageUseCasesTest, ReminderSettingsUseCasesTest

### Community 174 - "clockDigits"
Cohesion: 0.39
Nodes (3): clockDigits(), isAfternoon(), TimeTextTest

### Community 176 - "StatusPill.kt"
Cohesion: 0.13
Nodes (10): RenterStatus, Late, NoBillYet, Paid, PartPaid, Unpaid, colors(), label() (+2 more)

### Community 184 - "MVI unidirectional pattern"
Cohesion: 0.40
Nodes (3): formatRupees expect/actual (Indian grouping), NavEvent one-shot SharedFlow, UiState sealed interface (Loading, Error, Content)

## Knowledge Gaps
- **153 isolated node(s):** `UnitTaken`, `InvalidBackup`, `DriveNotConnected`, `NothingToBackUp`, `DriveUnavailable` (+148 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 853 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **101 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `DomainError` connect `DomainError` to `FixedChargeId`, `RecordPaymentScreen.kt`, `Screen Test Helpers`, `AddressPickerViewModelTest`, `Create Bill Screen`, `Rent Increase and Billing Month`, `Add Renter Screen`, `Home Screen`, `DriveBackupWorker.kt`, `MonthsViewModel`, `BillingMonth`, `CreateBillViewModelTest.kt`, `SettingsScreen.kt`, `RenterDetailScreen.kt`, `RenterDetailViewModelTest.kt`, `Modules.kt`, `Paise`, `AddressPickerScreen.kt`, `CreateBillViewModel`, `DriveBackupViewModel`, `DomainErrorText.kt`, `MonthDetailScreen.kt`, `AddRenterViewModelTest.kt`, `GoogleDriveRepository.kt`, `IosReminderScheduler.kt`, `FakeAddressRepository`, `RenterId`, `MviViewModel`, `Outcome`, `MessageEditScreen.kt`, `Modules.kt`, `BackupCodec.kt`, `HomeViewModel`, `MessageKind`, `SettingsIntent`, `DriveBackupScreen.kt`, `BillingMonthTest`, `MeterPhotoStore`, `DriveBackupViewModelTest.kt`, `DriveUseCasesTest`, `GoogleDriveRepositoryTest.kt`, `DataModule.kt`?**
  _High betweenness centrality (0.148) - this node is a cross-community bridge._
- **Are the 21 inferred relationships involving `RenterId` (e.g. with `.aRenterWithNoBillHasNothingToMuteAndNothingChanges()` and `.aStorageFailureIsReported()`) actually correct?**
  _`RenterId` has 21 INFERRED edges - model-reasoned connections that need verification._
- **What connects `UnitTaken`, `InvalidBackup`, `DriveNotConnected` to the rest of the system?**
  _153 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `FixedChargeId` be split into smaller, more focused modules?**
  _Cohesion score 0.11264367816091954 - nodes in this community are weakly interconnected._
- **Why does `RenterId` connect `RenterId` to `FixedChargeId`, `RecordPaymentScreen.kt`, `Screen Test Helpers`, `AddRenterViewModelTest`, `RenterLeavingUseCasesTest`, `AddressPickerViewModelTest`, `.useCase`, `BillId`, `Create Bill Screen`, `Rent Increase and Billing Month`, `.viewModel`, `Add Renter Screen`, `RoomRentIncreaseRepositoryTest`, `Home Screen`, `RecordPaymentUseCaseTest`, `.encode`, `.useCase`, `BuildBillUseCaseTest`, `PaymentFormTest.kt`, `BillingMonth`, `RenterMonthTest`, `FakeAddressRepository`, `CreateBillViewModelTest.kt`, `AppNavigation.kt`, `RenterDetailScreen.kt`, `RenterDetailViewModelTest.kt`, `BillMapperTest`, `.viewModel`, `Paise`, `getvalue`, `CreateBillViewModel`, `FakeRenterRepository`, `.plan`, `HomeIntent`, `RecordPaymentViewModelTest`, `MonthDetailScreen.kt`, `FakeRenterRepository`, `AddRenterViewModelTest.kt`, `ReminderNotificationDelegate.kt`, `SaveRenterUseCaseTest`, `DomainError`, `ReminderSyncTest`, `.summary`, `RoomBillRepositoryTest`, `CreateBillUseCase`, `MviViewModel`, `Outcome`, `.renter`, `ReminderNotifications.kt`, `Modules.kt`, `ReminderActionReceiver.kt`, `MessageKind`, `RoomPaymentRepositoryTest`, `FakeBillRepository`, `.months`, `RemoveBillUseCaseTest`, `MonthsViewModelTest`, `DataModule.kt`, `UpdateRenterUseCase`?**
  _High betweenness centrality (0.134) - this node is a cross-community bridge._
- **Are the 6 inferred relationships involving `Paise` (e.g. with `.aRateIsAtMostNinetyNineRupeesSoAMissingDecimalPointIsCaught()` and `.parsesAPaymentWithUpToTwoDecimals()`) actually correct?**
  _`Paise` has 6 INFERRED edges - model-reasoned connections that need verification._
- **Should `RecordPaymentScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.09195402298850575 - nodes in this community are weakly interconnected._
# 1. Lista e paketave

Kodi ndjek arkitekturën me katër shtresa. Për çdo shtresë ka një paketë, dhe brenda saj një nënpaketë për secilin modul. Kështu secili modul kalon nëpër të gjitha shtresat, siç kërkohet në arkitekturën me shtresa. Të gjitha paketat janë nën paketën kryesore com.renttools.

## Paketat e përbashkëta

com.renttools përmban klasën Main, e cila i krijon objektet e të gjitha shtresave, i lidh me njëra-tjetrën dhe ekzekuton një skenar të plotë të sistemit.

com.renttools.common përmban klasat e përbashkëta për të gjitha modulet: DateRange (periudha me datë fillimi dhe mbarimi), BusinessException (gabimi kur shkelet një rregull biznesi) dhe IdGenerator (krijimi i identifikuesve). Kjo paketë është pjesë e skeletit të përbashkët të grupit.

## Shtresa e prezantimit

- com.renttools.presentation.inventory: InventoryUI (Beqir Gjikokaj)
- com.renttools.presentation.booking: BookingUI (Drion Gegollaj)
- com.renttools.presentation.rental: RentalUI (Oltion Demukaj)
- com.renttools.presentation.billing: BillingUI (Auron Blakaj)

## Shtresa e aplikacionit

- com.renttools.application.inventory: InventoryService, AvailabilityService, ToolView
- com.renttools.application.booking: BookingService, ReservationDetails
- com.renttools.application.rental: RentalService, ReturnResult
- com.renttools.application.billing: BillingService, InvoiceRequest, InvoiceDetails

## Shtresa e domenit

- com.renttools.domain.inventory: InventoryManager, Tool, ToolUnit, Maintenance, UnitAllocation, UnitStatus, UnitCondition
- com.renttools.domain.booking: ReservationManager, Customer, Reservation, ReservationItem, ReservationState, ConfirmedState, ActiveState, CompletedState, CancelledState
- com.renttools.domain.rental: RentalManager, Rental, Return, RentedItem, RentalStatus
- com.renttools.domain.billing: InvoiceManager, Invoice, Payment, InvoiceStatus, PaymentMethod, LateFeeStrategy, DailyRateLateFeeStrategy, FixedLateFeeStrategy

## Shtresa e qasjes në të dhëna

- com.renttools.data.inventory: ToolRepository, MaintenanceRepository, AllocationRepository
- com.renttools.data.booking: CustomerRepository, ReservationRepository
- com.renttools.data.rental: RentalRepository
- com.renttools.data.billing: InvoiceRepository, PaymentRepository

## Varësitë ndërmjet paketave

Paketat presentation varen vetëm nga paketat application të të njëjtit modul. Paketat application varen nga paketat domain të të njëjtit modul dhe, kur duhet, nga paketat application të moduleve të tjera. Paketat domain varen nga paketat data të të njëjtit modul. Të gjitha paketat mund ta përdorin paketën common.

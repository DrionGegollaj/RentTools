# 2. Hartëzimi ndërmjet modeleve

## 2.1 Nga modeli konceptual te klasat e dizajnit

Klasat e modelit konceptual janë vendosur në shtresën e domenit të modulit përkatës. Gjatë dizajnimit janë shtuar edhe klasat menaxhuese, repository-t, gjendjet e rezervimit dhe strategjitë për tarifat e vonesës.

| Klasa konceptuale | Klasa e dizajnit | Paketa | Repository |
|---|---|---|---|
| Tool | Tool | domain.inventory | ToolRepository |
| ToolUnit | ToolUnit | domain.inventory | ToolRepository |
| Maintenance | Maintenance | domain.inventory | MaintenanceRepository |
| Customer | Customer | domain.booking | CustomerRepository |
| Reservation | Reservation | domain.booking | ReservationRepository |
| ReservationItem | ReservationItem | domain.booking | ReservationRepository |
| Rental | Rental | domain.rental | RentalRepository |
| Return | Return | domain.rental | RentalRepository |
| Invoice | Invoice | domain.billing | InvoiceRepository |
| Payment | Payment | domain.billing | PaymentRepository |

Atributet e derivuara /subtotal dhe /totalAmount janë implementuar si metoda ReservationItem.subtotal(days) dhe Invoice.totalAmount().

Për statuset përdoren enumeracionet UnitStatus, RentalStatus dhe InvoiceStatus. Gjendjet e rezervimit menaxhohen përmes ReservationState.

Brenda moduleve përdoren referencat ndërmjet objekteve, ndërsa ndërmjet moduleve përdoren identifikuesit. Për shembull, Rental ruan reservationId dhe Invoice ruan rentalId.

Klasa UnitAllocation është shtuar për të evidentuar periudhat kur njësitë e veglave janë të zëna, pa pasur nevojë të lexohen rezervimet direkt nga moduli Booking Management.

## 2.2 Hartëzimi i moduleve në paketa

| Moduli | Paketat |
|---|---|
| Inventory & Availability | presentation.inventory, application.inventory, domain.inventory, data.inventory |
| Booking Management | presentation.booking, application.booking, domain.booking, data.booking |
| Rental & Returns | presentation.rental, application.rental, domain.rental, data.rental |
| Billing & Payments | presentation.billing, application.billing, domain.billing, data.billing |

Paketa bazë e projektit është com.renttools.

Klasat e përbashkëta DateRange, BusinessException dhe IdGenerator vendosen në paketën common.

Komponentët e përshkruar në SAD janë implementuar si klasa, ndërsa ndërfaqet ndërmjet moduleve realizohen përmes metodave publike të shërbimeve.
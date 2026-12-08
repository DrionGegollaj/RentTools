# 6. Hartimi ndërmjet modeleve

Në këtë seksion tregojmë si lidhet modeli konceptual me arkitekturën e sistemit. Secila klasë konceptuale i takon një moduli dhe bëhet klasë e shtresës së domenit në atë modul. Ruajtja e saj bëhet përmes një repository-je në shtresën e të dhënave, ndërsa operacionet që e përdorin kalojnë përmes shërbimit të modulit në shtresën e aplikacionit.

| Klasa konceptuale | Moduli | Shërbimi në Application | Repository në Data Access |
|---|---|---|---|
| Tool | Inventory & Availability | InventoryService | ToolRepository |
| ToolUnit | Inventory & Availability | InventoryService, AvailabilityService | ToolRepository |
| Maintenance | Inventory & Availability | InventoryService | MaintenanceRepository |
| Customer | Booking Management | BookingService | CustomerRepository |
| Reservation | Booking Management | BookingService | ReservationRepository |
| ReservationItem | Booking Management | BookingService | ReservationRepository |
| Rental | Rental & Returns | RentalService | RentalRepository |
| Return | Rental & Returns | RentalService | RentalRepository |
| Invoice | Billing & Payments | BillingService | InvoiceRepository |
| Payment | Billing & Payments | BillingService | PaymentRepository |

ToolUnit dhe ReservationItem ruhen bashkë me klasën që i përmban, pra ToolUnit përmes ToolRepository dhe ReservationItem përmes ReservationRepository. Kjo përputhet me modelin konceptual, ku ReservationItem është pjesë e rezervimit (kompozim) dhe ToolUnit i përket një vegle (agregim).

Disa lidhje të modelit konceptual janë ndërmjet klasave që i takojnë moduleve të ndryshme: ReservationItem me ToolUnit, Reservation me Rental dhe Rental me Invoice. Në arkitekturë, këto lidhje nuk bëhen me referencë të drejtpërdrejtë te objekti i modulit tjetër, por përmes identifikuesit të tij. Për shembull, ReservationItem e ruan vetëm unitId të njësisë, dhe kur i duhen të dhëna për njësinë, moduli Booking Management e pyet modulin Inventory & Availability. Në të njëjtën mënyrë, Rental e ruan reservationId, ndërsa Invoice e ruan rentalId. Kështu modulet mbeten të ndara dhe respektohet rregulli që komunikimi ndërmjet tyre bëhet vetëm përmes shërbimeve.

Në dizajnin e detajuar, secili modul do të bëhet një grup paketash, një për secilën shtresë, dhe klasat e tabelës do të vendosen në paketat përkatëse.
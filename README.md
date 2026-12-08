# RentTools

RentTools është një sistem për menaxhimin e dhënies me qira të veglave të punës.

## Informacionet e projektit

- Universiteti: UBT
- Drejtimi: Shkenca Kompjuterike
- Lënda: Dizajni i Sistemit të Softuerit
- Profesoresha: PhD(c) Greta Ahma
- Arkitektura: Layered Architecture

## Anëtarët dhe përgjegjësitë

| Anëtari | Moduli | Paketat | Klasat konceptuale |
|---|---|---|---|
| Drion Gegollaj | Booking Management | TBD | Customer, Reservation, ReservationItem |
| Auron Blakaj | Billing & Payments | TBD | Invoice, Payment |
| Oltion Demukaj | Rental & Returns | TBD | Rental, Return |
| Beqir Gjikokaj | Inventory & Availability | TBD | Tool, ToolUnit, Maintenance |

Paketat dhe klasat e implementimit do të përcaktohen gjatë dizajnit të detajuar të sistemit.

## Arkitektura

Sistemi përdor Layered Architecture me katër shtresa:

- Presentation Layer
- Application Layer
- Domain Layer
- Data Access Layer

Secili modul zhvillohet duke respektuar strukturën dhe varësitë ndërmjet shtresave.

## Dokumentacioni

- [Modeli konceptual](docs/Modeli-Konceptual/README.md)
- [Klasat konceptuale](docs/Modeli-Konceptual/ConceptualClasses.md)
- [Diagrami UML](docs/Modeli-Konceptual/ConceptualModel.png)
- [Dokumenti i modelit konceptual](docs/Modeli-Konceptual/RentTools-ConceptualModel.docx)
- [Dokumenti i arkitekturës (SAD)](docs/Software-Architecture/README.md)

## Fazat e projektit

- [x] Përshkrimi fillestar i projektit
- [x] Zgjedhja e arkitekturës
- [x] Identifikimi i klasave konceptuale
- [x] Diagrami konceptual UML
- [x] Dokumentimi i modelit konceptual
- [ ] Software Architecture Document (SAD)
- [ ] Detailed Design Document (DDD)
- [ ] Implementimi
- [ ] Testimi
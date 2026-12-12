# Inventory & Availability

Përgjegjës: Beqir Gjikokaj

Moduli Inventory & Availability merret me veglat, njësitë e tyre fizike, mirëmbajtjen dhe disponueshmërinë. Ai është moduli bazë i sistemit, sepse modulet e tjera e pyesin atë nëse një njësi është e lirë dhe i njoftojnë kur njësia merret ose kthehet.

## Modeli statik

![Diagrami statik i Inventory & Availability](StaticDiagram.png)

Moduli kalon nëpër të katër shtresat. Në shtresën e prezantimit është InventoryUI, që e përdor stafi. Në shtresën e aplikacionit ka dy shërbime: InventoryService për veglat, njësitë, statusin dhe mirëmbajtjen, dhe AvailabilityService për disponueshmërinë dhe zënien e njësive. Në shtresën e domenit janë InventoryManager dhe klasat Tool, ToolUnit, Maintenance dhe UnitAllocation. Në shtresën e të dhënave janë ToolRepository, MaintenanceRepository dhe AllocationRepository.

Moduli nuk varet nga asnjë modul tjetër. Booking Management përdor AvailabilityService, ndërsa Rental & Returns përdor InventoryService.

## Modeli dinamik

![Diagrami i sekuencës për kontrollin e disponueshmërisë](SequenceDiagram.png)

Diagrami tregon si moduli Booking Management kërkon njësi të lira dhe si i zë ato. InventoryManager merr njësitë e veglës dhe për secilën kontrollon nëse është në mirëmbajtje dhe nëse ka zënie që mbivendosen me periudhën e kërkuar. Pastaj Booking Management kërkon zënien e njësisë. Zënia bëhet në mënyrë të sinkronizuar: nëse njësia është zënë ndërkohë nga një kërkesë tjetër, kërkesa refuzohet.

## DeSCRIPTR

### S – Gjendjet

Çdo njësi fizike ka një status (AVAILABLE, RENTED ose IN_MAINTENANCE) dhe një gjendje fizike (GOOD ose DAMAGED). Për çdo periudhë, një njësi është ose e lirë ose e zënë nga një rezervim. Mirëmbajtja është e hapur ose e mbyllur.

### C – Bashkëpunimet

Stafi punon përmes InventoryUI për të shtuar vegla dhe njësi dhe për të menaxhuar mirëmbajtjen. Moduli Booking Management thërret AvailabilityService kur krijon ose anulon një rezervim. Moduli Rental & Returns thërret InventoryService kur veglat merren me qira dhe kur kthehen.

### R – Përgjegjësitë

Moduli ruan veglat, njësitë fizike, mirëmbajtjet dhe zëniet e njësive nga rezervimet. Ai vendos nëse një njësi është e lirë për një periudhë, e zë dhe e liron njësinë, ndryshon statusin kur njësia merret ose kthehet, dhe hap automatikisht mirëmbajtje kur njësia kthehet e dëmtuar.

### I – Ndërfaqja

Shërbimet që ofron AvailabilityService:

isAvailable(unitId, from, to): boolean
- Parakushti: njësia ekziston dhe from nuk është pas to.
- Paskushti: kthen true nëse njësia nuk është në mirëmbajtje dhe nuk ka zënie që mbivendoset me periudhën; asgjë nuk ndryshon.

findAvailableUnits(toolId, from, to): List
- Parakushti: vegla ekziston.
- Paskushti: kthen listën e njësive të lira të veglës për atë periudhë; lista mund të jetë bosh.

reserveUnit(unitId, reservationId, from, to)
- Parakushti: isAvailable(unitId, from, to) është true.
- Paskushti: regjistrohet zënia e njësisë për rezervimin; pas kësaj njësia nuk është e lirë për asnjë periudhë që mbivendoset.

releaseReservation(reservationId)
- Parakushti: asnjë.
- Paskushti: hiqen të gjitha zëniet e rezervimit.

getDailyPrice(toolId): double
- Parakushti: vegla ekziston.
- Paskushti: kthen çmimin ditor të veglës.

Shërbimet që ofron InventoryService për modulet e tjera:

updateUnitStatus(unitId, RENTED)
- Parakushti: njësia ekziston dhe ka statusin AVAILABLE.
- Paskushti: njësia kalon në RENTED.

registerReturnedUnit(unitId, damaged, date)
- Parakushti: njësia ekziston.
- Paskushti: nëse njësia është e dëmtuar, kalon në IN_MAINTENANCE me gjendje DAMAGED dhe hapet një mirëmbajtje; përndryshe kalon në AVAILABLE.

Moduli nuk kërkon shërbime nga modulet e tjera.

### P – Vetitë

Performanca: kontrolli i disponueshmërisë për një vegël me 500 njësi përfundon brenda 1 sekonde. Besueshmëria: zënia e njësisë bëhet në mënyrë të sinkronizuar, kështu që dy kërkesa të njëkohshme nuk mund ta zënë të njëjtën njësi. Njësitë në mirëmbajtje nuk shfaqen kurrë si të lira.

### T – Kalimet mes gjendjeve

Njësia e re është AVAILABLE. Kalon në RENTED kur klienti e merr, dhe nga RENTED kthehet në AVAILABLE nëse kthehet në gjendje të mirë ose në IN_MAINTENANCE nëse kthehet e dëmtuar. Njësia AVAILABLE mund të dërgohet në mirëmbajtje nga stafi. Kur mbyllet mirëmbajtja, njësia kthehet në AVAILABLE me gjendje GOOD. Një njësi RENTED nuk mund të dërgohet në mirëmbajtje.

### R – Marrëdhëniet

Inventory & Availability nuk varet nga asnjë modul tjetër. E përdorin Booking Management (përmes AvailabilityService) dhe Rental & Returns (përmes InventoryService).

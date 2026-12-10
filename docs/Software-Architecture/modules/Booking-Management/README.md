# Booking Management

**Përgjegjës:** Drion Gegollaj

Ky modul menaxhon klientët dhe rezervimet. Klientët mund të rezervojnë online, ndërsa stafi mund t’i krijojë rezervimet në sportel. Çdo rezervim mund të përfshijë disa vegla dhe një njësi fizike caktohet për secilën prej tyre.

## Modeli statik

![Diagrami statik i Booking Management](StaticDiagram.png)

Moduli përbëhet nga katër shtresa:

- **Prezantimi:** `BookingUI`, që përdoret nga portali online dhe paneli i stafit.
- **Aplikacioni:** `BookingService`, që ofron funksionet e modulit.
- **Domeni:** `ReservationManager`, që zbaton rregullat e rezervimeve, si dhe klasat `Customer`, `Reservation`, `ReservationItem` dhe gjendjet e rezervimit.
- **Të dhënat:** `CustomerRepository` dhe `ReservationRepository`.

Booking Management përdor modulin **Inventory & Availability** për të kontrolluar dhe rezervuar njësitë e lira. Moduli **Rental & Returns** përdor shërbimet `getReservation`, `markRented` dhe `markCompleted`.

## Modeli dinamik

![Diagrami i sekuencës për krijimin e rezervimit](SequenceDiagram.png)

Diagrami paraqet krijimin e një rezervimi online. Klienti zgjedh veglat dhe datat, pastaj `BookingService` kontrollon me modulin Inventory & Availability nëse ka njësi të lira për secilën vegël.

Nëse të gjitha veglat janë të disponueshme, njësitë rezervohen, rezervimi ruhet dhe klienti merr konfirmimin. Nëse mungon qoftë edhe një njësi, rezervimi nuk krijohet dhe klienti njoftohet.

## DeSCRIPTR

### S – Gjendjet

Rezervimi ka katër gjendje, të cilat merren përmes `getReservation`:

- `CONFIRMED` – rezervimi është krijuar dhe njësitë janë rezervuar.
- `ACTIVE` – veglat janë marrë me qira.
- `COMPLETED` – të gjitha veglat janë kthyer.
- `CANCELLED` – rezervimi është anuluar.

Klienti mund të jetë i regjistruar ose i paregjistruar.

### C – Bashkëpunimet

Klienti ose punonjësi përdor `BookingUI`, e cila thërret shërbimet e `BookingService`.

Gjatë krijimit të rezervimit, `BookingService` komunikon me `AvailabilityService` për të kontrolluar njësitë e lira, për të marrë çmimin ditor dhe për t’i rezervuar njësitë. Kur një rezervim anulohet, njësitë lirohen në Inventory.

Moduli Rental & Returns thërret `markRented` kur klienti merr veglat dhe `markCompleted` pasi të jenë kthyer të gjitha.

### R – Përgjegjësitë

Moduli ruan të dhënat e klientëve dhe rezervimeve, përfshirë periudhën, veglat, njësitë e caktuara dhe çmimin ditor.

Ai krijon rezervimin vetëm kur ka njësi të lira për të gjitha veglat, llogarit çmimin total dhe menaxhon gjendjen e rezervimit. Gjithashtu, refuzon kalime të pavlefshme, si anulimi i një rezervimi që është tashmë aktiv.

### I – Ndërfaqja

**Shërbimet që ofron:**

`registerCustomer(firstName, lastName, email, phone): String`

- **Parakushti:** Emri dhe mbiemri nuk janë bosh, email-i është i vlefshëm dhe nuk është përdorur më parë.
- **Paskushti:** Krijohet klienti dhe kthehet identifikuesi i tij.

`createReservation(customerId, toolIds, from, to): String`

- **Parakushti:** Klienti ekziston, lista e veglave nuk është bosh, data e fillimit nuk është pas datës së mbarimit dhe çdo vegël ka të paktën një njësi të lirë.
- **Paskushti:** Krijohet rezervimi në gjendjen `CONFIRMED`, me nga një artikull për secilën vegël. Njësitë rezervohen për periudhën e zgjedhur dhe kthehet identifikuesi i rezervimit. Nëse nuk ka njësi të lira për të gjitha veglat, rezervimi nuk krijohet dhe asnjë njësi nuk rezervohet.

`cancelReservation(reservationId)`

- **Parakushti:** Rezervimi ekziston dhe është në gjendjen `CONFIRMED`.
- **Paskushti:** Rezervimi kalon në `CANCELLED` dhe njësitë lirohen në Inventory.

`getReservation(reservationId): ReservationDetails`

- **Parakushti:** Rezervimi ekziston.
- **Paskushti:** Kthehen të dhënat e rezervimit pa ndryshuar gjendjen e tij.

`markRented(reservationId)`

- **Parakushti:** Rezervimi është në gjendjen `CONFIRMED`.
- **Paskushti:** Rezervimi kalon në `ACTIVE`.

`markCompleted(reservationId)`

- **Parakushti:** Rezervimi është në gjendjen `ACTIVE`.
- **Paskushti:** Rezervimi kalon në `COMPLETED`.

**Shërbimet që kërkon nga Inventory & Availability:** `findAvailableUnits`, `getDailyPrice`, `reserveUnit` dhe `releaseReservation`.

### P – Vetitë

- **Besueshmëria:** E njëjta njësi nuk mund të rezervohet dy herë për periudha që mbivendosen, edhe nëse rezervimet bëhen njëkohësisht.
- **Performanca:** Rezervimi i deri në 10 veglave përfundon brenda 2 sekondave.
- **Përdorshmëria:** Portali online dhe paneli i stafit përdorin të njëjtat rregulla rezervimi.

### T – Kalimet mes gjendjeve

Rezervimi krijohet në gjendjen `CONFIRMED`. Prej aty mund të kalojë në `CANCELLED` nëse anulohet, ose në `ACTIVE` kur klienti merr veglat. Nga `ACTIVE` kalon në `COMPLETED` pasi të kthehen të gjitha veglat.

`CANCELLED` dhe `COMPLETED` janë gjendje përfundimtare. Kalimet e tjera refuzohen.

### R – Marrëdhëniet

Booking Management përdor modulin Inventory & Availability dhe përdoret nga Rental & Returns. Nuk ka lidhje të drejtpërdrejtë me Billing & Payments.
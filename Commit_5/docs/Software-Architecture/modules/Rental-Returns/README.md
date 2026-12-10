# Rental & Returns

Përgjegjës: Oltion Demukaj

Moduli Rental & Returns merret me marrjen e veglave me qira dhe me kthimin e tyre. Ai e kthen një rezervim në qira kur klienti vjen në pikën e shërbimit, regjistron kthimin e secilës njësi, kontrollon gjendjen e saj dhe llogarit vonesën. Kur kthehen të gjitha njësitë, moduli e mbyll qiranë dhe nis faturimin.

## Modeli statik

![Diagrami statik i Rental & Returns](StaticDiagram.png)

Moduli kalon nëpër të katër shtresat. Në shtresën e prezantimit është RentalUI, që e përdor stafi. Në shtresën e aplikacionit është RentalService. Në shtresën e domenit janë RentalManager dhe klasat Rental, Return dhe RentedItem. Në shtresën e të dhënave është RentalRepository.

Ky është moduli që bashkëpunon me më shumë module: përdor Booking Management për rezervimin, Inventory & Availability për statusin e njësive dhe Billing & Payments për krijimin e faturës.

## Modeli dinamik

![Diagrami i sekuencës për kthimin e veglës](SequenceDiagram.png)

Diagrami paraqet rrjedhën kryesore në formë të thjeshtuar; ruajtja në RentalRepository paraqitet, ndërsa njoftimi i Booking Management nuk paraqitet si pjesëmarrës i veçantë.

Punonjësi e regjistron kthimin përmes RentalUI, e cila ia kalon kërkesën RentalService. RentalManager e regjistron kthimin te qiraja, llogarit ditët e vonesës dhe e ruan qiranë përmes RentalRepository. Pastaj RentalService e njofton modulin Inventory & Availability për njësinë e kthyer: nëse është e dëmtuar, njësia kalon në mirëmbajtje, përndryshe bëhet sërish e lirë. Kur janë kthyer të gjitha njësitë e qirasë, RentalService i kërkon modulit Billing & Payments të krijojë faturën, duke i dërguar për secilën njësi çmimin ditor, ditët e planifikuara, ditët e vonesës dhe nëse është e dëmtuar. Në fund, punonjësit i shfaqet rezultati i kthimit dhe fatura.

## DeSCRIPTR

### S – Gjendjet

Qiraja është ACTIVE derisa të kthehen të gjitha njësitë dhe COMPLETED pasi kthehet njësia e fundit. Për çdo njësi të qirasë shihet nëse është kthyer, me sa ditë vonesë dhe nëse është kthyer e dëmtuar.

### C – Bashkëpunimet

Punonjësi punon përmes RentalUI. Kur klienti i merr veglat, RentalService merr rezervimin nga Booking Management, hap qiranë, e kalon rezervimin në ACTIVE dhe njësitë në RENTED te Inventory & Availability. Kur kthehet një njësi, RentalService e regjistron kthimin dhe njofton Inventory. Kur kthehet njësia e fundit, njofton Booking Management që rezervimi ka përfunduar dhe i kërkon Billing & Payments ta krijojë faturën.

### R – Përgjegjësitë

Moduli ruan qiratë (rezervimi, klienti, periudha e planifikuar, data e marrjes dhe njësitë) dhe kthimet (data, gjendja dhe ditët e vonesës). Ai hap qira vetëm për rezervime të konfirmuara, nuk lejon dy qira për të njëjtin rezervim, nuk lejon që e njëjta njësi të kthehet dy herë, llogarit vonesën dhe e mbyll qiranë kur kthehen të gjitha njësitë.

### I – Ndërfaqja

Shërbimet që ofron:

startRental(reservationId, pickupDate): String
- Parakushti: rezervimi ekziston, është në gjendjen CONFIRMED dhe nuk ka qira tjetër për të.
- Paskushti: krijohet një qira ACTIVE me të gjitha njësitë e rezervimit, rezervimi kalon në ACTIVE, njësitë kalojnë në RENTED dhe kthehet identifikuesi i qirasë.

registerReturn(rentalId, itemId, damaged, date): ReturnResult
- Parakushti: qiraja është ACTIVE dhe artikulli është pjesë e saj dhe ende nuk është kthyer.
- Paskushti: regjistrohet kthimi me ditët e vonesës, që janë diferenca ndërmjet datës së kthimit dhe datës së mbarimit të qirasë, ose zero nëse kthehet në kohë. Njësia në Inventory kalon në AVAILABLE ose në IN_MAINTENANCE. Nëse ishte njësia e fundit, qiraja dhe rezervimi kalojnë në COMPLETED, krijohet fatura dhe identifikuesi i saj kthehet në rezultat.

rentalStatus(rentalId): String
- Parakushti: qiraja ekziston.
- Paskushti: kthehet statusi i qirasë dhe numri i njësive të kthyera; asgjë nuk ndryshon.

Shërbimet që kërkon: getReservation, markRented dhe markCompleted nga Booking Management; updateUnitStatus dhe registerReturnedUnit nga Inventory & Availability; createInvoice nga Billing & Payments.

### P – Vetitë

Saktësia: vonesa llogaritet për çdo njësi veç e veç, edhe kur njësitë e një qiraje kthehen në ditë të ndryshme. Besueshmëria: fatura krijohet vetëm një herë, kur kthehet njësia e fundit. Performanca: regjistrimi i një kthimi përfundon brenda 2 sekondave.

### T – Kalimet mes gjendjeve

Qiraja krijohet në ACTIVE kur klienti i merr veglat dhe kalon në COMPLETED kur regjistrohet kthimi i njësisë së fundit. Një qira COMPLETED nuk pranon më kthime.

### R – Marrëdhëniet

Rental & Returns varet nga Booking Management, Inventory & Availability dhe Billing & Payments. Asnjë modul tjetër nuk varet nga ai.

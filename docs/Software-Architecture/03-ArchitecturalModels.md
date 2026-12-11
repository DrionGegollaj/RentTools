# 3. Modelet arkitekturore

## 3.1 Modeli statik i sistemit

Modeli statik i RentTools është paraqitur me një diagram paketash. Diagrami tregon katër shtresat e sistemit, komponentët e secilit modul brenda shtresave dhe varësitë ndërmjet tyre.

![Diagrami i paketave](diagrams/PackageDiagram.png)

Paketat janë vendosur njëra mbi tjetrën sipas renditjes së shtresave: Presentation, Application, Domain dhe Data Access. Brenda secilës shtresë, komponentët janë renditur sipas moduleve, kështu që secili modul formon një kolonë që kalon nëpër të katër shtresat.

Shigjetat ndërmjet shtresave tregojnë se çdo shtresë përdor vetëm shtresën direkt poshtë saj. Shigjetat brenda shtresës së aplikacionit tregojnë varësitë ndërmjet moduleve: BookingService përdor AvailabilityService për të gjetur dhe për të zënë njësitë e lira, ndërsa RentalService përdor BookingService për rezervimin, InventoryService për statusin e njësive dhe BillingService për krijimin e faturës. Modulet Inventory & Availability dhe Billing & Payments nuk varen nga asnjë modul tjetër.

## 3.2 Modelet e moduleve

Secili anëtar ka përgatitur për modulin e vet një diagram statik dhe një diagram sekuence. Diagrami statik tregon kolonën e modulit nëpër shtresa dhe lidhjet me modulet e tjera, ndërsa diagrami i sekuencës tregon rastin kryesor të përdorimit të modulit. Të gjitha diagramet e sekuencës përfshijnë së paku dy module.

- Inventory & Availability – modules/Inventory-Availability: kontrolli i disponueshmërisë dhe zënia e njësisë (Booking Management dhe Inventory & Availability).
- Booking Management – modules/Booking-Management: krijimi i rezervimit online (Booking Management dhe Inventory & Availability).
- Rental & Returns – modules/Rental-Returns: regjistrimi i kthimit të veglës (Rental & Returns, Inventory & Availability dhe Billing & Payments).
- Billing & Payments – modules/Billing-Payments: krijimi i faturës dhe regjistrimi i pagesës (Rental & Returns dhe Billing & Payments).

## 3.3 Modeli dinamik i sistemit

Rrjedha e plotë e sistemit lidh të katër modulet. Klienti rezervon online dhe Booking Management zë njësitë te Inventory & Availability. Kur klienti vjen në pikën e shërbimit, Rental & Returns e hap qiranë, e kalon rezervimin në gjendjen ACTIVE dhe njësitë në RENTED. Gjatë kthimit, Rental & Returns i kthen njësitë në Inventory, ku njësitë e dëmtuara kalojnë në mirëmbajtje. Kur kthehet njësia e fundit, rezervimi mbyllet dhe Billing & Payments krijon faturën. Pagesa regjistrohet në sportel, edhe në disa pjesë.

Diagrami i sekuencës për kthimin e veglës është modeli dinamik kryesor i sistemit, sepse në të marrin pjesë tre module.

![Diagrami i sekuencës për kthimin e veglës](modules/Rental-Returns/SequenceDiagram.png)

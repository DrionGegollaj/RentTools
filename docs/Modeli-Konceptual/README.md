# RentTools - Modeli konceptual

## Përshkrimi i projektit

RentTools është një sistem për menaxhimin e dhënies me qira të veglave të punës. Sistemi mundëson menaxhimin e inventarit, rezervimeve, dhënies me qira, kthimit të veglave, faturimit dhe pagesave.

## Qëllimi

Qëllimi i sistemit është digjitalizimi dhe thjeshtimi i procesit të dhënies me qira të veglave, duke përmirësuar organizimin e inventarit dhe menaxhimin e rezervimeve.

## Modulet funksionale

- Inventory & Availability
- Booking Management
- Rental & Returns
- Billing & Payments

## Rregullat e biznesit

1. Një klient mund të krijojë disa rezervime.
2. Çdo rezervim duhet të përmbajë të paktën një vegël.
3. Një rezervim mund të përmbajë disa vegla.
4. Disponueshmëria kontrollohet për periudhën e kërkuar.
5. E njëjta njësi fizike nuk mund të ketë rezervime aktive me periudha që mbivendosen.
6. Veglat në mirëmbajtje nuk mund të rezervohen për periudhën e mirëmbajtjes.
7. Dhënia me qira realizohet në bazë të një rezervimi.
8. Kthimi dhe gjendja e secilës vegël regjistrohen në sistem.
9. Vonesat dhe dëmtimet mund të shkaktojnë tarifa shtesë.
10. Pagesat lidhen me faturën përkatëse.

## Klasat konceptuale

Modeli konceptual përmban 10 klasa:

Customer, Tool, ToolUnit, Maintenance, Reservation, ReservationItem, Rental, Return, Invoice dhe Payment.

Përshkrimi i detajuar gjendet në ConceptualClasses.md.

## Diagrami konceptual UML

![Conceptual Model](ConceptualModel.png)

## Dokumenti përfundimtar

Dokumentacioni i plotë i modelit konceptual gjendet në RentTools-ConceptualModel.docx.
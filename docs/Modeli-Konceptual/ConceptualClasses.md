# RentTools - Klasat konceptuale

## 1. Customer
Përfaqëson klientin që përdor sistemin për rezervimin e veglave.

Atributet:
- customerId
- firstName
- lastName
- email
- phoneNumber

## 2. Tool
Përfaqëson një lloj vegle që ofrohet për dhënie me qira.

Atributet:
- toolId
- name
- description
- category
- dailyPrice

## 3. ToolUnit
Përfaqëson një njësi fizike të veglës.

Atributet:
- unitId
- serialNumber
- condition
- status

## 4. Maintenance
Përfaqëson mirëmbajtjen dhe servisimin e një njësie të veglës.

Atributet:
- maintenanceId
- startDate
- endDate
- description
- cost
- status

## 5. Reservation
Përfaqëson rezervimin e krijuar nga një klient.

Atributet:
- reservationId
- creationDate
- startDate
- endDate
- status

## 6. ReservationItem
Përfaqëson një njësi vegle brenda një rezervimi.
Mundëson rezervimin e disa veglave në një rezervim të vetëm.

Atributet:
- itemId
- dailyPrice
- subtotal

## 7. Rental
Përfaqëson procesin e dhënies me qira të veglave të rezervuara.

Atributet:
- rentalId
- pickupDate
- expectedReturnDate
- status

## 8. Return
Përfaqëson kthimin e një njësie të veglës dhe kontrollin e gjendjes së saj.

Atributet:
- returnId
- returnDate
- toolCondition
- damageDescription

## 9. Invoice
Përfaqëson faturën e krijuar për një qira.

Atributet:
- invoiceId
- issueDate
- rentalAmount
- lateFee
- damageFee
- totalAmount
- status

## 10. Payment
Përfaqëson pagesën e realizuar nga klienti.

Atributet:
- paymentId
- paymentDate
- amount
- paymentMethod
- status

## Ndarja sipas moduleve

### Inventory & Availability
- Tool
- ToolUnit
- Maintenance

### Booking Management
- Customer
- Reservation
- ReservationItem

### Rental & Returns
- Rental
- Return

### Billing & Payments
- Invoice
- Payment

## Diagrami konceptual

![Conceptual Model](ConceptualModel.png)

Diagrami paraqet klasat konceptuale, atributet, asociacionet, multiplicitetet, agregimin dhe kompozimin.
Nuk kemi ndryshuar logjikën e punës së kolegut. Kemi korrigjuar emërtimet, drejtshkrimin dhe formatimin, si dhe kemi lidhur diagramin me dokumentacionin.
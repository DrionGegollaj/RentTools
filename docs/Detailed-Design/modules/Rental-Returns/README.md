# Rental & Returns – dizajni i detajuar

Përgjegjës: Oltion Demukaj

## Diagrami i klasave

![Diagrami i klasave i Rental & Returns](ClassDiagram.png)

RentalUI e përdor RentalService. RentalService koordinon marrjen dhe kthimin e veglave dhe bashkëpunon me BookingService, InventoryService dhe BillingService. Rezultatin e kthimit ia kthen ndërfaqes si ReturnResult. RentalManager në shtresën e domenit e krijon qiranë, regjistron kthimet dhe e ruan qiranë përmes RentalRepository. Rental përbëhet nga njësitë e marra (RentedItem) dhe nga kthimet (Return), dhe e mban statusin në RentalStatus.

## DeSCRIPTR

De – Moduli përbëhet nga klasat RentalUI, RentalService, ReturnResult, RentalManager, Rental, RentedItem, Return, RentalStatus dhe RentalRepository.

S – Rental është ACTIVE ose COMPLETED. Çdo Return ruan datën e kthimit, nëse njësia është e dëmtuar dhe ditët e vonesës.

C – RentalUI thërret RentalService. RentalService thërret RentalManager, si dhe BookingService (getReservation, markRented, markCompleted), InventoryService (updateUnitStatus, registerReturnedUnit) dhe BillingService (createInvoice). RentalManager thërret Rental dhe RentalRepository.

R – RentalService: koordinimi me modulet e tjera dhe përgatitja e kërkesës për faturë. RentalManager: hapja e qirasë (një qira për rezervim) dhe regjistrimi i kthimeve. Rental: llogaritja e vonesës, kontrolli që artikulli është pjesë e qirasë dhe nuk është kthyer, dhe mbyllja kur kthehen të gjitha. RentalRepository: ruajtja dhe kërkimi.

I – Metodat publike janë në diagramin e klasave. Specifikimet e operacioneve kryesore janë më poshtë.

P – Vonesa llogaritet për çdo kthim veç e veç. Qiraja kalon në COMPLETED automatikisht kur numri i kthimeve barazohet me numrin e njësive, kështu që fatura krijohet vetëm një herë.

T – Rental krijohet ACTIVE dhe kalon në COMPLETED kur regjistrohet kthimi i fundit. Një Rental COMPLETED nuk pranon kthime.

R – Rental përbëhet nga RentedItem dhe Return (kompozim) dhe e lidh rezervimin përmes reservationId. RentalService varet nga shërbimet e tri moduleve të tjera.

## Specifikimet e operacioneve

Klasa Rental

registerReturn(returnId, reservationItemId, damaged, returnDate): Return
- Parakushti: qiraja është ACTIVE, reservationItemId është një nga njësitë e qirasë dhe për të nuk është regjistruar kthim.
- Paskushti: qiraja ka një kthim të ri me lateDays = lateDays(returnDate). Nëse numri i kthimeve është i barabartë me numrin e njësive, statusi është COMPLETED. Kthehet objekti Return.

lateDays(returnDate): long
- Parakushti: asnjë.
- Paskushti: kthen numrin e ditëve ndërmjet datës së mbarimit të qirasë dhe returnDate, ose 0 nëse returnDate nuk është pas datës së mbarimit; qiraja nuk ndryshon.

Klasa RentalService

startRental(reservationId, pickupDate): String
- Parakushti: rezervimi ekziston, është CONFIRMED dhe nuk ka qira.
- Paskushti: ekziston një qira ACTIVE me njësitë e rezervimit; rezervimi është ACTIVE; çdo njësi është RENTED; kthehet identifikuesi i qirasë.

registerReturn(rentalId, itemId, damaged, date): ReturnResult
- Parakushti: si te Rental.registerReturn.
- Paskushti: kthimi është regjistruar dhe njësia në Inventory është AVAILABLE ose IN_MAINTENANCE. Nëse qiraja është COMPLETED, rezervimi është COMPLETED dhe ekziston një faturë për qiranë, identifikuesi i së cilës është në rezultat.

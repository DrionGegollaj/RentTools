# Booking Management – dizajni i detajuar

Përgjegjës: Drion Gegollaj

## Diagrami i klasave

![Diagrami i klasave i Booking Management](ClassDiagram.png)

BookingUI në paketën presentation.booking e përdor vetëm BookingService. BookingService koordinon rastet e përdorimit dhe bashkëpunon me AvailabilityService të modulit Inventory & Availability. Për shtresën e prezantimit dhe për modulin Rental & Returns kthen objektin ReservationDetails. ReservationManager në shtresën e domenit i zbaton rregullat dhe i ruan klientët dhe rezervimet përmes CustomerRepository dhe ReservationRepository. Reservation përbëhet nga një ose më shumë ReservationItem dhe e mban gjendjen e vet në një objekt ReservationState.

## Modeli projektimi State

Gjendjet e rezervimit janë realizuar me modelin State. ReservationState është ndërfaqe me metodat name, cancel, startRental dhe complete, dhe ka katër implementime: ConfirmedState, ActiveState, CompletedState dhe CancelledState. Reservation nuk përmban kushte për gjendjet, por ia delegon veprimin gjendjes aktuale. Për shembull, ConfirmedState.cancel e kalon rezervimin në CancelledState, ndërsa ActiveState.cancel hedh gabim, sepse rezervimi në qira nuk anulohet.

## DeSCRIPTR

De – Moduli përbëhet nga klasat BookingUI, BookingService, ReservationDetails, ReservationManager, Customer, Reservation, ReservationItem, ReservationState me katër gjendjet, CustomerRepository dhe ReservationRepository.

S – Reservation ka gjendjen CONFIRMED, ACTIVE, COMPLETED ose CANCELLED, të cilën e mban objekti ReservationState. Repository-t mbajnë klientët dhe rezervimet e ruajtura.

C – BookingUI thërret BookingService. BookingService thërret ReservationManager dhe AvailabilityService. ReservationManager krijon dhe ndryshon objektet Customer dhe Reservation dhe i ruan përmes repository-ve. Reservation krijon ReservationItem dhe bashkëpunon me gjendjen aktuale.

R – BookingService: rastet e përdorimit dhe komunikimi me Inventory. ReservationManager: rregullat (klienti ekziston, email unik, rezervimi ka së paku një artikull) dhe ruajtja. Reservation: artikujt, totali dhe kalimet e gjendjeve. ReservationItem: njësia, vegla, çmimi ditor dhe nëntotali. Repository-t: ruajtja dhe kërkimi.

I – Metodat publike janë në diagramin e klasave. Specifikimet e operacioneve kryesore janë më poshtë.

P – Rezervimi ruhet vetëm pasi të jenë zënë me sukses të gjitha njësitë, kështu që nuk mbetet asnjë rezervim i pjesshëm. Lista e artikujve kthehet vetëm për lexim, që të mos ndryshohet nga jashtë.

T – CONFIRMED kalon në CANCELLED me cancel ose në ACTIVE me startRental. ACTIVE kalon në COMPLETED me complete. Kalimet e tjera hedhin IllegalStateException.

R – Reservation përbëhet nga ReservationItem (kompozim). Reservation ka një ReservationState (asociacion). Katër gjendjet e realizojnë ReservationState. Customer lidhet me Reservation përmes customerId. BookingService varet nga AvailabilityService.

## Specifikimet e operacioneve

Klasa Reservation

addItem(toolId, unitId, dailyPrice): void
- Parakushti: njësia unitId nuk është shtuar më parë në këtë rezervim.
- Paskushti: rezervimi ka një artikull të ri me identifikuesin "<idRezervimit>/<numri>", veglën, njësinë dhe çmimin ditor; numri i artikujve rritet për një.

cancel(): void
- Parakushti: rezervimi është në gjendjen CONFIRMED.
- Paskushti: rezervimi është në gjendjen CANCELLED.

startRental(): void
- Parakushti: rezervimi është në gjendjen CONFIRMED.
- Paskushti: rezervimi është në gjendjen ACTIVE.

complete(): void
- Parakushti: rezervimi është në gjendjen ACTIVE.
- Paskushti: rezervimi është në gjendjen COMPLETED.

total(): double
- Parakushti: asnjë.
- Paskushti: kthen shumën e nëntotaleve të të gjitha artikujve, ku nëntotali është çmimi ditor herë numri i ditëve të periudhës; rezervimi nuk ndryshon.

Klasa BookingService

createReservation(customerId, toolIds, from, to): String
- Parakushti: klienti ekziston, toolIds nuk është bosh, from nuk është pas to, dhe për çdo vegël ka së paku një njësi të lirë që nuk është zgjedhur tashmë në këtë rezervim.
- Paskushti: ekziston një rezervim i ri CONFIRMED me një artikull për çdo vegël; çdo njësi e zgjedhur është e zënë në Inventory për periudhën; kthehet identifikuesi i rezervimit. Nëse parakushti nuk plotësohet, hidhet BusinessException dhe nuk ruhet asgjë.

# 2. Stili arkitekturor

## 2.1 Arkitektura me shtresa

Për RentTools kemi zgjedhur arkitekturën me shtresa (Layered Architecture). Sistemi ndahet në katër shtresa dhe secila prej tyre ka përgjegjësinë e vet.

Shtresa e prezantimit (Presentation) është pjesa që e sheh përdoruesi. Në RentTools ajo ka dy ndërfaqe: portalin online, ku klienti sheh veglat dhe bën rezervim, dhe panelin e stafit, ku punonjësi punon me rezervimet, dorëzimin, kthimin dhe pagesat. Kjo shtresë vetëm i shfaq të dhënat dhe i merr veprimet e përdoruesit, pa përmbajtur rregulla biznesi.

Shtresa e aplikacionit (Application) i koordinon veprimet e sistemit, si krijimi i një rezervimi ose regjistrimi i një kthimi. Ajo i thërret objektet e domenit dhe, kur duhet, edhe shërbimet e moduleve të tjera.

Shtresa e domenit (Domain) përmban entitetet dhe rregullat e biznesit, për shembull që një njësi nuk mund të rezervohet në dy periudha që mbivendosen, që një vegël në mirëmbajtje nuk është e disponueshme, ose si llogariten tarifat për vonesë dhe dëmtim.

Shtresa e qasjes në të dhëna (Data Access) merret me ruajtjen dhe leximin e të dhënave nga databaza.

## 2.2 Rregulli i varësive

Çdo shtresë e thërret vetëm shtresën që është direkt poshtë saj: Presentation thërret Application, Application thërret Domain dhe Domain thërret Data Access. Një shtresë e poshtme nuk e thërret kurrë një shtresë më të lartë.

Modulet komunikojnë me njëri-tjetrin vetëm në shtresën e aplikacionit, përmes shërbimeve që secili modul i ofron. Kjo do të thotë se një modul nuk i qaset direkt databazës ose entiteteve të një moduli tjetër. Për shembull, Booking Management nuk e lexon vetë tabelën e veglave, por e pyet modulin Inventory & Availability nëse një njësi është e lirë.

## 2.3 Vendosja e moduleve në shtresa

Në arkitekturën me shtresa, secili modul kalon nëpër të katër shtresat dhe secili anëtar i grupit i punon pjesët e modulit të vet në çdo shtresë. Në shtresën e domenit, përveç entiteteve, çdo modul ka një klasë menaxhuese (Manager) që i zbaton rregullat e biznesit dhe që e thërret shtresën e të dhënave. Kështu shtresa e aplikacionit nuk e kapërcen shtresën e domenit.

Moduli Inventory & Availability ka InventoryUI në shtresën e prezantimit, InventoryService dhe AvailabilityService në shtresën e aplikacionit, InventoryManager bashkë me klasat Tool, ToolUnit, Maintenance dhe UnitAllocation në shtresën e domenit, si dhe ToolRepository, MaintenanceRepository dhe AllocationRepository në shtresën e qasjes në të dhëna.

Moduli Booking Management ka BookingUI në shtresën e prezantimit, BookingService në shtresën e aplikacionit, ReservationManager bashkë me klasat Customer, Reservation, ReservationItem dhe gjendjet e rezervimit në shtresën e domenit, si dhe CustomerRepository dhe ReservationRepository në shtresën e qasjes në të dhëna. BookingUI përdoret si në portalin online të klientit, ashtu edhe në panelin e stafit.

Moduli Rental & Returns ka RentalUI në shtresën e prezantimit, RentalService në shtresën e aplikacionit, RentalManager bashkë me klasat Rental, Return dhe RentedItem në shtresën e domenit dhe RentalRepository në shtresën e qasjes në të dhëna.

Moduli Billing & Payments ka BillingUI në shtresën e prezantimit, BillingService në shtresën e aplikacionit, InvoiceManager bashkë me klasat Invoice, Payment dhe strategjitë e tarifës së vonesës në shtresën e domenit, si dhe InvoiceRepository dhe PaymentRepository në shtresën e qasjes në të dhëna.

Klasat e entiteteve janë klasat e modelit konceptual, të ndara sipas moduleve. Pak klasa të përbashkëta, si DateRange për periudhat dhe BusinessException për shkeljen e rregullave, janë në paketën common dhe i përkasin skeletit të përbashkët të grupit.

## 2.4 Ndërfaqet ndërmjet moduleve

Këtu janë shërbimet që ofron dhe që kërkon secili modul. Parakushtet dhe paskushtet e secilit shërbim janë te DeSCRIPTR i modulit përkatës.

Inventory & Availability ofron përmes AvailabilityService shërbimet isAvailable(unitId, from, to), findAvailableUnits(toolId, from, to), reserveUnit(unitId, reservationId, from, to), releaseReservation(reservationId) dhe getDailyPrice(toolId), ndërsa përmes InventoryService ofron updateUnitStatus(unitId, status) dhe registerReturnedUnit(unitId, damaged, date). Ky modul nuk kërkon shërbime nga modulet e tjera.

Booking Management ofron shërbimet registerCustomer(...), createReservation(customerId, toolIds, from, to), cancelReservation(reservationId), getReservation(reservationId), markRented(reservationId) dhe markCompleted(reservationId). Për të gjetur dhe për të zënë njësitë e lira, ky modul përdor shërbimet e AvailabilityService.

Rental & Returns ofron shërbimet startRental(reservationId, pickupDate) dhe registerReturn(rentalId, itemId, damaged, date). Ky modul përdor getReservation, markRented dhe markCompleted nga Booking Management, updateUnitStatus dhe registerReturnedUnit nga Inventory & Availability, si dhe createInvoice nga Billing & Payments.

Billing & Payments ofron shërbimet createInvoice(request), registerPayment(invoiceId, amount, method), getInvoice(invoiceId) dhe changeLateFeePolicy(strategy). Të dhënat për faturën i merr nga moduli Rental & Returns, kur kthehen të gjitha njësitë e një qiraje.

Siç shihet, Booking Management dhe Rental & Returns varen nga Inventory & Availability, Rental & Returns varet edhe nga Booking Management dhe e thërret Billing & Payments për krijimin e faturës. Inventory & Availability dhe Billing & Payments nuk varen nga asnjë modul tjetër, dhe nuk kemi varësi rrethore ndërmjet moduleve. Ndërmjet moduleve nuk kalojnë objekte të domenit, por vetëm identifikues (p.sh. unitId, reservationId) dhe objekte të thjeshta me të dhëna.

## 2.5 Pse e zgjodhëm këtë stil

E zgjodhëm arkitekturën me shtresa sepse RentTools ka shumë rregulla biznesi, si kontrolli i periudhave, mirëmbajtja, vonesat dhe dëmtimet, dhe kjo arkitekturë na lejon t'i mbajmë të gjitha në shtresën e domenit, të ndara nga ndërfaqja dhe nga databaza.

Një arsye tjetër është se sistemi ka dy ndërfaqe, portalin online dhe panelin e stafit, të cilat përdorin të njëjtën logjikë. Rregulli që një njësi nuk rezervohet dy herë shkruhet vetëm një herë dhe vlen njësoj si për rezervimin online, ashtu edhe për atë në sportel. Nëse më vonë shtojmë, për shembull, një aplikacion mobil, ndryshon vetëm shtresa e prezantimit. E njëjta vlen edhe nëse ndërrojmë databazën, sepse ndryshon vetëm shtresa e qasjes në të dhëna.

Kjo ndarje e bën më të lehtë edhe testimin, sepse logjikën e biznesit mund ta testojmë pa ndërfaqe grafike dhe pa databazë reale. Gjithashtu, na ndihmon në punën në grup, sepse secili anëtar punon në modulin e vet nëpër të gjitha shtresat, ndërsa ndarja në shtresa dhe rregulli i varësive janë të përbashkëta.

Në fund, RentTools është sistem ku përdoruesi bën një kërkesë dhe pret përgjigje menjëherë, si krijimi i rezervimit ose regjistrimi i pagesës. Nuk përpunon rrjedha të vazhdueshme të dhënash, që do të kërkonin pipe-and-filter, dhe nuk ka shumë ngjarje të pavarura, që do të kërkonin arkitekturë të bazuar në ngjarje. Krahasimin më të detajuar me alternativat do ta shkruajmë te seksioni i arsyetimit.
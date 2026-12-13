# 3. Arsyetimi i dizajnit të detajuar

## 3.1 Klasat Manager

Në secilin modul kemi vendosur një klasë menaxhuese në shtresën e domenit: InventoryManager, ReservationManager, RentalManager dhe InvoiceManager.

Këto klasa zbatojnë rregullat e biznesit dhe komunikojnë me repository-t. Kështu shtresa e aplikacionit nuk e kapërcen shtresën e domenit.

## 3.2 Komunikimi ndërmjet moduleve

Modulet komunikojnë përmes shërbimeve duke përdorur identifikues dhe objekte të thjeshta me të dhëna, si ReservationDetails, InvoiceRequest dhe ReturnResult.

Kjo na mundëson të ndryshojmë klasat brenda një moduli pa ndikuar drejtpërdrejt në modulet e tjera.

## 3.3 State Pattern

State Pattern përdoret për menaxhimin e gjendjeve të rezervimit.

Ndërfaqja ReservationState implementohet nga ConfirmedState, ActiveState, CompletedState dhe CancelledState.

Klasa Reservation ia delegon veprimet cancel, startRental dhe complete gjendjes aktuale. Në këtë mënyrë shmangim përsëritjen e kushteve if/else.

## 3.4 Strategy Pattern

Strategy Pattern përdoret për llogaritjen e tarifave të vonesës.

LateFeeStrategy ka dy implementime: DailyRateLateFeeStrategy dhe FixedLateFeeStrategy.

InvoiceManager përdor strategjinë aktive, e cila mund të ndryshohet përmes metodës changeLateFeePolicy të BillingService.

## 3.5 Rezervimet e njëkohshme

Për kontrollin e disponueshmërisë përdoret klasa UnitAllocation.

Metoda allocate në InventoryManager është e sinkronizuar dhe kontrollon disponueshmërinë para regjistrimit të zënies. Kjo parandalon që e njëjta njësi të rezervohet njëkohësisht për periudha që mbivendosen.

## 3.6 Ruajtja e të dhënave

Në këtë version të projektit, repository-t i ruajnë të dhënat në memorie duke përdorur koleksionet e Java-s.

Kjo e thjeshton implementimin dhe testimin. Në të ardhmen repository-t mund të përshtaten për ruajtjen e të dhënave në databazë.

## 3.7 Menaxhimi i gabimeve

BusinessException përdoret kur shkelet një rregull i biznesit.

Shtresa e prezantimit e kap gabimin dhe ia shfaq përdoruesit mesazhin përkatës, pa e ndërprerë programin.
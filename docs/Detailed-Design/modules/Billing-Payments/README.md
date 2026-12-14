# Billing & Payments – dizajni i detajuar

Përgjegjës: Auron Blakaj

## Diagrami i klasave

![Diagrami i klasave i Billing & Payments](ClassDiagram.png)

BillingUI e përdor BillingService. BillingService merr nga RentalService një InvoiceRequest me një rresht për çdo njësi të kthyer dhe ia kthen ndërfaqes të dhënat e faturës si InvoiceDetails. InvoiceManager në shtresën e domenit llogarit tarifat, krijon faturat, regjistron pagesat dhe i ruan përmes InvoiceRepository dhe PaymentRepository. Invoice ka shumë Payment dhe statusin InvoiceStatus.

## Modeli projektimi Strategy

Llogaritja e tarifës së vonesës është realizuar me modelin Strategy. LateFeeStrategy është ndërfaqe me metodat calculate dhe description. DailyRateLateFeeStrategy llogarit ditët e vonesës herë çmimin ditor herë një koeficient (në sistem është 1.5), ndërsa FixedLateFeeStrategy llogarit një shumë fikse për çdo ditë. InvoiceManager e mban strategjinë aktive dhe e përdor në metodën lateFee. Strategjia mund të ndërrohet me BillingService.changeLateFeePolicy pa ndryshuar asnjë klasë tjetër.

## DeSCRIPTR

De – Moduli përbëhet nga klasat BillingUI, BillingService, InvoiceRequest, InvoiceDetails, InvoiceManager, Invoice, Payment, InvoiceStatus, PaymentMethod, LateFeeStrategy, DailyRateLateFeeStrategy, FixedLateFeeStrategy, InvoiceRepository dhe PaymentRepository.

S – Invoice është UNPAID, PARTIALLY_PAID ose PAID. InvoiceManager e mban strategjinë aktive të vonesës.

C – RentalService dhe BillingUI thërrasin BillingService. BillingService thërret InvoiceManager. InvoiceManager thërret strategjinë aktive, Invoice dhe repository-t.

R – BillingService: llogaritja e shumave nga rreshtat e kërkesës dhe kthimi i të dhënave të faturës. InvoiceManager: tarifat, një faturë për qira dhe regjistrimi i pagesave. Invoice: totali, shuma e paguar, borxhi i mbetur dhe statusi. Payment: të dhënat e pagesës dhe kontrolli që shuma është pozitive.

I – Metodat publike janë në diagramin e klasave. Specifikimet e operacioneve kryesore janë më poshtë.

P – Totali i faturës nuk ruhet, por llogaritet nga shumat (atribut i derivuar), kështu që nuk mund të dalë jashtë përputhjes. Pagesa mbi borxhin refuzohet para se të ruhet.

T – UNPAID kalon në PARTIALLY_PAID ose në PAID me pagesë. PARTIALLY_PAID kalon në PAID kur borxhi bëhet zero. PAID nuk pranon pagesa.

R – Invoice lidhet me Payment (një me shumë). InvoiceManager ka një LateFeeStrategy (asociacion). DailyRateLateFeeStrategy dhe FixedLateFeeStrategy e realizojnë LateFeeStrategy.

## Specifikimet e operacioneve

Klasa Invoice

totalAmount(): double
- Parakushti: asnjë.
- Paskushti: kthen rentalAmount + lateFee + damageFee; fatura nuk ndryshon.

remainingAmount(): double
- Parakushti: asnjë.
- Paskushti: kthen totalAmount() minus shumën e të gjitha pagesave; fatura nuk ndryshon.

addPayment(payment): void
- Parakushti: statusi nuk është PAID dhe shuma e pagesës nuk është më e madhe se remainingAmount().
- Paskushti: pagesa është në listën e pagesave të faturës; statusi është PAID nëse remainingAmount() është zero, përndryshe PARTIALLY_PAID. Nëse parakushti nuk plotësohet, hidhet BusinessException dhe fatura nuk ndryshon.

Klasa InvoiceManager

lateFee(lateDays, dailyPrice): double
- Parakushti: lateDays nuk është negativ dhe dailyPrice është më i madh se zero.
- Paskushti: kthen 0 nëse lateDays është 0, përndryshe rezultatin e strategjisë aktive për lateDays dhe dailyPrice.

createInvoice(rentalId, customerId, rentalAmount, lateFee, damageFee, date): Invoice
- Parakushti: nuk ekziston faturë për rentalId.
- Paskushti: ekziston një faturë e re UNPAID me këto shuma dhe datë, e ruajtur në InvoiceRepository.

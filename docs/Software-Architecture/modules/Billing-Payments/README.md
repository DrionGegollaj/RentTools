# Billing & Payments

Përgjegjës: Auron Blakaj

Moduli Billing & Payments merret me faturat dhe pagesat. Ai krijon faturën kur mbyllet një qira, llogarit shumën e qirasë dhe tarifat për vonesë e dëmtim, dhe regjistron pagesat, përfshirë edhe pagesat e pjesshme.

## Modeli statik

![Diagrami statik i Billing & Payments](StaticDiagram.png)

Moduli kalon nëpër të katër shtresat. Në shtresën e prezantimit është BillingUI, që e përdor stafi. Në shtresën e aplikacionit është BillingService. Në shtresën e domenit janë InvoiceManager, klasat Invoice dhe Payment, si dhe ndërfaqja LateFeeStrategy me strategjitë e tarifës së vonesës. Në shtresën e të dhënave janë InvoiceRepository dhe PaymentRepository.

Moduli nuk varet nga modulet e tjera. E përdor moduli Rental & Returns, i cili e thërret createInvoice kur kthehen të gjitha njësitë e një qiraje.

## Modeli dinamik

![Diagrami i sekuencës për faturën dhe pagesën](SequenceDiagram.png)

Diagrami ka dy pjesë. Në pjesën e parë, RentalService kërkon krijimin e faturës. Për çdo njësi të kthyer, InvoiceManager llogarit tarifën e vonesës përmes strategjisë aktive dhe tarifën e dëmtimit, pastaj krijon faturën dhe e ruan. Në pjesën e dytë, punonjësi regjistron një pagesë. Nëse shuma nuk e kalon borxhin e mbetur, pagesa ruhet dhe statusi i faturës ndryshon; përndryshe pagesa refuzohet.

## DeSCRIPTR

### S – Gjendjet

Fatura ka tri gjendje: UNPAID (e papaguar), PARTIALLY_PAID (e paguar pjesërisht) dhe PAID (e paguar plotësisht). Nga jashtë shihet edhe politika aktive për tarifën e vonesës.

### C – Bashkëpunimet

Moduli Rental & Returns thërret BillingService kur mbyllet një qira. Punonjësi punon përmes BillingUI për të parë faturën dhe për të regjistruar pagesat. Brenda modulit, InvoiceManager e përdor strategjinë aktive LateFeeStrategy për të llogaritur tarifën e vonesës.

### R – Përgjegjësitë

Moduli ruan faturat (qiraja, klienti, data, shuma e qirasë, tarifa e vonesës, tarifa e dëmtimit) dhe pagesat (shuma, mënyra dhe data). Ai llogarit shumat, nuk lejon dy fatura për të njëjtën qira, nuk pranon pagesë më të madhe se borxhi i mbetur dhe e mban statusin e faturës në përputhje me shumën e paguar.

### I – Ndërfaqja

Shërbimet që ofron:

createInvoice(request): String
- Parakushti: qiraja nuk ka faturë dhe kërkesa ka së paku një rresht.
- Paskushti: krijohet një faturë UNPAID. Shuma e qirasë është shuma e çmimit ditor herë numri i ditëve të planifikuara për çdo njësi, tarifa e vonesës llogaritet nga strategjia aktive për ditët e vonesës, ndërsa tarifa e dëmtimit është pesë herë çmimi ditor për çdo njësi të dëmtuar. Totali është shuma e këtyre të treve. Kthehet identifikuesi i faturës.

registerPayment(invoiceId, amount, method): InvoiceDetails
- Parakushti: fatura ekziston, nuk është PAID dhe shuma është më e madhe se zero dhe jo më e madhe se borxhi i mbetur.
- Paskushti: pagesa ruhet; fatura kalon në PARTIALLY_PAID nëse mbetet borxh, ose në PAID nëse borxhi bëhet zero.

getInvoice(invoiceId): InvoiceDetails
- Parakushti: fatura ekziston.
- Paskushti: kthehen të dhënat e faturës dhe asgjë nuk ndryshon.

changeLateFeePolicy(strategy)
- Parakushti: strategjia e re është dhënë.
- Paskushti: faturat e reja llogarisin vonesën me strategjinë e re; faturat ekzistuese nuk ndryshojnë.

Moduli nuk kërkon shërbime nga modulet e tjera. Të dhënat që i duhen i merr në kërkesën që i dërgon Rental & Returns.

### P – Vetitë

Saktësia: totali i faturës është gjithmonë shuma e qirasë, e vonesës dhe e dëmtimit, dhe statusi përputhet gjithmonë me shumën e paguar. Modifikueshmëria: një politikë e re për tarifën e vonesës shtohet si klasë e re, pa ndryshuar InvoiceManager.

### T – Kalimet mes gjendjeve

Fatura krijohet në UNPAID. Me një pagesë më të vogël se borxhi kalon në PARTIALLY_PAID, dhe me pagesën që e mbyll borxhin kalon në PAID. Nga PARTIALLY_PAID mund të pranojë pagesa të tjera derisa të bëhet PAID. Një faturë PAID nuk pranon më pagesa.

### R – Marrëdhëniet

Billing & Payments nuk varet nga asnjë modul tjetër dhe përdoret nga moduli Rental & Returns.

# 5. Atributet e cilësisë – Utility tree

Pema e dobisë tregon atributet e cilësisë që janë më të rëndësishme për RentTools. Secili anëtar ka dy skenarë për modulin e vet. Çdo skenar ka dy vlerësime: rëndësinë për biznesin dhe vështirësinë e realizimit, me H (e lartë), M (mesatare) ose L (e ulët).

## Pema

Dobia e sistemit RentTools

- Besueshmëria
  - (H, H) S1 – Dy klientë rezervojnë online të njëjtën njësi në të njëjtën kohë; sistemi e pranon vetëm njërin rezervim dhe tjetri merr mesazh që njësia nuk është e lirë. (Drion Gegollaj, Booking Management)
  - (H, L) S4 – Një njësi e kthyer e dëmtuar kalon automatikisht në mirëmbajtje dhe nuk shfaqet e lirë derisa të mbyllet mirëmbajtja. (Beqir Gjikokaj, Inventory & Availability)
  - (H, M) S5 – Kur njësitë e një qiraje kthehen në ditë të ndryshme, vonesa llogaritet saktë për secilën njësi. (Oltion Demukaj, Rental & Returns)
  - (H, L) S8 – Sistemi refuzon pagesën më të madhe se borxhi i mbetur dhe statusi i faturës përputhet gjithmonë me shumën e paguar. (Auron Blakaj, Billing & Payments)
- Performanca
  - (H, M) S3 – Kontrolli i disponueshmërisë për një vegël me 500 njësi kthen përgjigje brenda 1 sekonde. (Beqir Gjikokaj, Inventory & Availability)
- Përdorshmëria
  - (M, M) S2 – Klienti krijon një rezervim për tri vegla nga portali online në më pak se 2 minuta dhe me jo më shumë se 4 hapa. (Drion Gegollaj, Booking Management)
- Modifikueshmëria
  - (M, M) S6 – Shtimi i mundësisë për zgjatjen e qirasë kërkon ndryshime vetëm në Rental & Returns dhe Booking Management, pa prekur Billing & Payments, dhe kryhet brenda 2 ditëve. (Oltion Demukaj, Rental & Returns)
  - (M, L) S7 – Një politikë e re për tarifën e vonesës shtohet brenda 1 dite si klasë e re, pa ndryshuar InvoiceManager. (Auron Blakaj, Billing & Payments)

## Skenari S1 në detaje

Skenari i rezervimit të njëkohshëm është zgjedhur për përshkrim të detajuar, sepse ka rëndësinë dhe vështirësinë më të lartë dhe sepse rezervimi online e bën këtë rast real.

- Burimi: dy klientë që përdorin portalin online.
- Stimuli: të dy dërgojnë në të njëjtën kohë kërkesë për të rezervuar të njëjtën njësi për periudha që mbivendosen.
- Mjedisi: sistemi punon normalisht, me disa përdorues njëkohësisht.
- Artefakti: moduli Inventory & Availability, konkretisht metoda allocate e InventoryManager, që e thërret AvailabilityService.reserveUnit.
- Përgjigja: kërkesa që arrin e para e zë njësinë dhe rezervimi i saj konfirmohet. Kërkesa e dytë e gjen njësinë të zënë, nuk krijon rezervim dhe klienti merr mesazh që vegla nuk është e lirë për atë periudhë.
- Masa e përgjigjes: zero rezervime që mbivendosen për të njëjtën njësi, dhe klienti i dytë njoftohet brenda 2 sekondave.

Si realizohet në dizajn: para çdo zënieje, InventoryManager kontrollon sërish nëse njësia është e lirë, dhe metoda allocate është e sinkronizuar, kështu që dy kërkesa nuk mund ta kontrollojnë dhe ta zënë njësinë në të njëjtën kohë. Booking Management e krijon rezervimin vetëm pasi të jenë zënë me sukses të gjitha njësitë.

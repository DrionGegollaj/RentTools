# RentTools – Dokumenti i dizajnit të detajuar (DDD)

Në këtë folder gjendet dizajni i detajuar i sistemit RentTools. Ai ndërtohet mbi dokumentin e arkitekturës dhe përshkruan klasat që janë implementuar në kod.

Dokumenti përbëhet nga këto pjesë:

1. Lista e paketave për tërë sistemin – 01-Packages.md
2. Niveli i mesëm dhe i ulët për secilin modul – folderi modules/. Secili modul ka diagramin e klasave, DeSCRIPTR në nivel klasash dhe specifikimet e operacioneve me parakusht dhe paskusht.
3. Hartimi ndërmjet modeleve – 02-Mapping.md
4. Arsyetimi i dizajnit të detajuar – 03-Rationale.md
5. Fjalori – 04-Glossary.md

Dizajni i secilit modul është punuar nga anëtari përgjegjës për atë modul: Drion Gegollaj për Booking Management, Auron Blakaj për Billing & Payments, Oltion Demukaj për Rental & Returns dhe Beqir Gjikokaj për Inventory & Availability.

Në dizajn janë përdorur dy modele projektimi: State në modulin Booking Management, për gjendjet e rezervimit, dhe Strategy në modulin Billing & Payments, për llogaritjen e tarifës së vonesës.

# 4. Fjalori

Vegël (Tool) – lloji i një vegle që jepet me qira, p.sh. trapan ose sharrë, me çmim ditor.

Njësi fizike (ToolUnit) – një copë konkrete e një vegle, me numër serik, gjendje fizike dhe status.

Disponueshmëri – njësia nuk është në mirëmbajtje dhe nuk është e zënë nga asnjë rezervim në periudhën e kërkuar.

Zënie (UnitAllocation) – shënimi që një njësi është rezervuar për një rezervim në një periudhë.

Mirëmbajtje (Maintenance) – riparimi ose servisimi i një njësie; gjatë saj njësia nuk mund të jepet me qira.

Rezervim (Reservation) – kërkesa e konfirmuar e një klienti për një ose më shumë vegla për një periudhë.

Artikull i rezervimit (ReservationItem) – një njësi brenda një rezervimi, me çmimin ditor.

Qira (Rental) – periudha kur klienti i ka marrë veglat e rezervuara.

Kthim (Return) – regjistrimi i kthimit të një njësie, me datën, gjendjen dhe ditët e vonesës.

Faturë (Invoice) – dokumenti me shumën e qirasë, tarifën e vonesës dhe tarifën e dëmtimit.

Pagesë (Payment) – një shumë e paguar për një faturë, e plotë ose e pjesshme.

Tarifë vonese – shuma shtesë për ditët kur njësia kthehet pas datës së mbarimit të qirasë.

Tarifë dëmtimi – shuma shtesë për një njësi që kthehet e dëmtuar.

Shtresë – një nivel i arkitekturës me përgjegjësi të caktuar: prezantimi, aplikacioni, domeni ose qasja në të dhëna.

Modul – një njësi funksionale e sistemit që kalon nëpër të gjitha shtresat dhe për të cilën është përgjegjës një anëtar.

Shërbim (Service) – klasë në shtresën e aplikacionit që koordinon një rast përdorimi dhe ofron ndërfaqen e modulit për modulet e tjera.

Menaxher (Manager) – klasë në shtresën e domenit që zbaton rregullat e biznesit të modulit dhe i ruan objektet përmes repository-ve.

Repository – klasë në shtresën e të dhënave që ruan dhe gjen objektet.

Record – klasë e thjeshtë Java që mban vetëm të dhëna, e përdorur për të kaluar të dhëna ndërmjet shtresave dhe moduleve.

State – model projektimi ku sjellja e një objekti varet nga gjendja e tij dhe secila gjendje është klasë më vete.

Strategy – model projektimi ku një algoritëm mund të ndërrohet me një tjetër pa ndryshuar klasën që e përdor.

DeSCRIPTR – mënyrë për të përshkruar një modul ose klasë: dekompozimi, gjendjet, bashkëpunimet, përgjegjësitë, ndërfaqja, vetitë, kalimet dhe marrëdhëniet.

Op-spec – specifikimi i një operacioni me parakusht dhe paskusht.

Parakusht – ajo që duhet të jetë e vërtetë para se të thirret operacioni.

Paskusht – ajo që është e vërtetë pasi operacioni përfundon me sukses.

Utility tree – pema e atributeve të cilësisë, me skenarë të vlerësuar sipas rëndësisë dhe vështirësisë.

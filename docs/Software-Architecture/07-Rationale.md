# 7. Arsyetimi i dizajnit

## Problemi

RentTools duhet të menaxhojë gjithë ciklin e qirasë së veglave: disponueshmërinë e njësive fizike, rezervimet online dhe në sportel, marrjen dhe kthimin e veglave, faturat dhe pagesat. Rregulli më i rëndësishëm është që e njëjta njësi të mos jepet dy herë për të njëjtën periudhë dhe që tarifat për vonesë e dëmtim të llogariten saktë.

## Kufizimet

Grupi ka katër anëtarë, kështu që sistemi duhet të ndahet në katër module me përgjegjësi të qarta dhe me punë të barabartë. Projekti duhet të përfundojë brenda semestrit, ndaj dizajni duhet të jetë i thjeshtë për t'u implementuar në Java pa korniza të mëdha. Sistemi ka dy ndërfaqe, portalin online dhe panelin e stafit, që duhet të përdorin të njëjtat rregulla. Stili i zgjedhur duhet të implementohet edhe në kod.

## Alternativat

Arkitektura me të dhëna të përbashkëta (shared-data) do të thoshte që të katër modulet të lexojnë dhe të shkruajnë drejtpërdrejt në një depo të përbashkët. Kjo do ta bënte zhvillimin fillestar më të shpejtë, por rregullat do të shpërndaheshin nëpër module dhe një ndryshim në skemë do t'i prekte të gjithë. Për rregullin e rezervimit të dyfishtë, çdo modul që shkruan në tabelën e zënieve do të duhej ta respektonte vetë. Prandaj e refuzuam.

Arkitektura e bazuar në ngjarje (event-driven) u shqyrtua për lidhjen ndërmjet kthimit dhe faturës: Rental & Returns do të publikonte ngjarjen "qiraja u mbyll" dhe Billing do ta dëgjonte. Kjo i ndan modulet edhe më shumë, por e bën rrjedhën asinkrone, më të vështirë për t'u ndjekur dhe testuar, dhe kërkon mekanizëm për shpërndarjen e ngjarjeve. Pjesa më e madhe e veprimeve në RentTools janë kërkesë dhe përgjigje e menjëhershme, kështu që përfitimi nuk e justifikon kompleksitetin.

Pipe-and-filter nuk përshtatet, sepse sistemi nuk përpunon rrjedha të vazhdueshme të dhënash.

U shqyrtua edhe arkitektura me tri shtresa (prezantimi, logjika e biznesit dhe të dhënat). E zgjodhëm variantin me katër shtresa që ta ndajmë koordinimin e rasteve të përdorimit dhe komunikimin me modulet e tjera (Application) nga rregullat e biznesit (Domain).

## Pse u zgjodh dizajni përfundimtar

Arkitektura me katër shtresa i mban rregullat e biznesit në shtresën e domenit, të ndara nga ndërfaqja dhe nga ruajtja e të dhënave, dhe i lejon të dy ndërfaqet ta përdorin të njëjtën logjikë. Secili modul kalon nëpër të gjitha shtresat, kështu që secili anëtar ka pjesën e vet në çdo shtresë, ndërsa skeleti i shtresave dhe rregulli i varësive janë të përbashkëta.

Modulet komunikojnë vetëm përmes shërbimeve të shtresës së aplikacionit dhe shkëmbejnë vetëm identifikues dhe të dhëna të thjeshta, jo objekte të domenit. Kështu një ndryshim brenda një moduli nuk i prek të tjerët.

Zëniet e njësive mbahen në modulin Inventory & Availability dhe jo në Booking Management. Në këtë mënyrë Inventory mund ta vendosë vetë disponueshmërinë pa u varur nga moduli i rezervimeve, dhe nuk krijohet varësi rrethore ndërmjet dy moduleve. Për të njëjtën arsye, Billing & Payments nuk e pyet Rental & Returns për të dhëna, por i merr ato në kërkesën për faturë.

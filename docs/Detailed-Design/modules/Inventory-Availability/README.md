# Inventory & Availability – dizajni i detajuar

Përgjegjës: Beqir Gjikokaj

## Diagrami i klasave

![Diagrami i klasave i Inventory & Availability](ClassDiagram.png)

InventoryUI e përdor InventoryService. Moduli ka dy shërbime: InventoryService për veglat, njësitë, statusin dhe mirëmbajtjen, dhe AvailabilityService për disponueshmërinë dhe zënien e njësive. Të dy i përdorin rregullat e InventoryManager. InventoryManager punon me Tool, ToolUnit, Maintenance dhe UnitAllocation dhe i ruan përmes ToolRepository, MaintenanceRepository dhe AllocationRepository. Një Tool ka shumë ToolUnit (agregim). Një ToolUnit mund të ketë shumë mirëmbajtje dhe shumë zënie në periudha të ndryshme.

## DeSCRIPTR

De – Moduli përbëhet nga klasat InventoryUI, InventoryService, AvailabilityService, ToolView, InventoryManager, Tool, ToolUnit, Maintenance, UnitAllocation, UnitStatus, UnitCondition, ToolRepository, MaintenanceRepository dhe AllocationRepository.

S – ToolUnit ka status (AVAILABLE, RENTED, IN_MAINTENANCE) dhe gjendje fizike (GOOD, DAMAGED). Maintenance është e hapur derisa të vendoset endDate. Zëniet tregojnë cilat periudha janë të zëna për secilën njësi.

C – InventoryUI thërret InventoryService. BookingService i modulit Booking Management thërret AvailabilityService, ndërsa RentalService i modulit Rental & Returns thërret InventoryService. Të dy shërbimet thërrasin InventoryManager, i cili thërret repository-t.

R – InventoryManager vendos disponueshmërinë dhe zë ose liron njësitë. Ai e ndryshon statusin kur njësia merret ose kthehet dhe hap e mbyll mirëmbajtjet. ToolUnit i kontrollon vetë kalimet e statusit të vet. Maintenance di nëse është e hapur. Repository-t ruajnë dhe gjejnë objektet.

I – Metodat publike janë në diagramin e klasave. Specifikimet e operacioneve kryesore janë më poshtë.

P – Metoda allocate është e sinkronizuar, kështu që dy kërkesa nuk e zënë të njëjtën njësi njëkohësisht. Kontrolli i disponueshmërisë kalon nëpër njësitë e një vegle dhe zëniet e tyre, gjë që është e shpejtë për numrin e njësive të një biznesi të vogël ose të mesëm.

T – ToolUnit kalon nga AVAILABLE në RENTED (markRented), nga RENTED në AVAILABLE ose IN_MAINTENANCE (markReturned), nga AVAILABLE në IN_MAINTENANCE (sendToMaintenance) dhe nga IN_MAINTENANCE në AVAILABLE (finishMaintenance).

R – Tool agregon ToolUnit. ToolUnit lidhet me Maintenance dhe UnitAllocation përmes unitId. InventoryService dhe AvailabilityService varen nga InventoryManager, dhe ai varet nga tri repository-t.

## Specifikimet e operacioneve

Klasa InventoryManager

isAvailable(unitId, period): boolean
- Parakushti: njësia unitId ekziston.
- Paskushti: kthen true vetëm nëse njësia nuk është IN_MAINTENANCE dhe asnjë zënie e saj nuk mbivendoset me period; asgjë nuk ndryshon.

allocate(unitId, reservationId, period): void
- Parakushti: isAvailable(unitId, period) është true.
- Paskushti: ekziston një zënie e re për njësinë, rezervimin dhe periudhën; isAvailable(unitId, p) kthen false për çdo periudhë p që mbivendoset me period. Nëse parakushti nuk plotësohet, hidhet BusinessException dhe asgjë nuk ndryshon.

release(reservationId): void
- Parakushti: asnjë.
- Paskushti: nuk ekziston asnjë zënie për rezervimin reservationId.

registerReturn(unitId, condition, date): void
- Parakushti: njësia unitId ekziston.
- Paskushti: gjendja fizike e njësisë është condition. Nëse condition është DAMAGED, statusi është IN_MAINTENANCE dhe ekziston një mirëmbajtje e re e hapur nga data date; përndryshe statusi është AVAILABLE.

completeMaintenance(maintenanceId, date): void
- Parakushti: mirëmbajtja ekziston dhe është e hapur.
- Paskushti: mirëmbajtja ka endDate = date; njësia e saj është AVAILABLE me gjendje GOOD.

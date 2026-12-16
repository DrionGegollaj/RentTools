package com.renttools;

import com.renttools.application.billing.BillingService;
import com.renttools.application.booking.BookingService;
import com.renttools.application.inventory.AvailabilityService;
import com.renttools.application.inventory.InventoryService;
import com.renttools.application.rental.RentalService;
import com.renttools.data.billing.InvoiceRepository;
import com.renttools.data.billing.PaymentRepository;
import com.renttools.data.booking.CustomerRepository;
import com.renttools.data.booking.ReservationRepository;
import com.renttools.data.inventory.AllocationRepository;
import com.renttools.data.inventory.MaintenanceRepository;
import com.renttools.data.inventory.ToolRepository;
import com.renttools.data.rental.RentalRepository;
import com.renttools.domain.billing.DailyRateLateFeeStrategy;
import com.renttools.domain.billing.InvoiceManager;
import com.renttools.domain.billing.PaymentMethod;
import com.renttools.domain.booking.ReservationManager;
import com.renttools.domain.inventory.InventoryManager;
import com.renttools.domain.rental.RentalManager;
import com.renttools.presentation.billing.BillingUI;
import com.renttools.presentation.booking.BookingUI;
import com.renttools.presentation.inventory.InventoryUI;
import com.renttools.presentation.rental.RentalUI;

import java.time.LocalDate;
import java.util.List;

/**
 * Pika e nisjes. Lidh shtresat (data → domain → application → presentation)
 * dhe ekzekuton një skenar të plotë: rezervim → qira → kthim → faturë → pagesë.
 */
public class Main {

    public static void main(String[] args) {
        // Data Access
        ToolRepository toolRepository = new ToolRepository();
        MaintenanceRepository maintenanceRepository = new MaintenanceRepository();
        AllocationRepository allocationRepository = new AllocationRepository();
        CustomerRepository customerRepository = new CustomerRepository();
        ReservationRepository reservationRepository = new ReservationRepository();
        RentalRepository rentalRepository = new RentalRepository();
        InvoiceRepository invoiceRepository = new InvoiceRepository();
        PaymentRepository paymentRepository = new PaymentRepository();

        // Domain
        InventoryManager inventoryManager = new InventoryManager(toolRepository, maintenanceRepository, allocationRepository);
        ReservationManager reservationManager = new ReservationManager(customerRepository, reservationRepository);
        RentalManager rentalManager = new RentalManager(rentalRepository);
        InvoiceManager invoiceManager = new InvoiceManager(invoiceRepository, paymentRepository,
                new DailyRateLateFeeStrategy(1.5));

        // Application
        InventoryService inventoryService = new InventoryService(inventoryManager);
        AvailabilityService availabilityService = new AvailabilityService(inventoryManager);
        BookingService bookingService = new BookingService(reservationManager, availabilityService);
        BillingService billingService = new BillingService(invoiceManager);
        RentalService rentalService = new RentalService(rentalManager, bookingService, inventoryService, billingService);

        // Presentation
        InventoryUI inventoryUI = new InventoryUI(inventoryService);
        BookingUI bookingUI = new BookingUI(bookingService);
        RentalUI rentalUI = new RentalUI(rentalService);
        BillingUI billingUI = new BillingUI(billingService);

        LocalDate from = LocalDate.of(2026, 12, 20);
        LocalDate to = LocalDate.of(2026, 12, 22);

        title("1. Inventari");
        String drill = inventoryUI.addTool("Trapan Bosch", "Vegla elektrike", 10);
        String drillUnit1 = inventoryUI.addUnit(drill, "BOS-001");
        String drillUnit2 = inventoryUI.addUnit(drill, "BOS-002");
        String saw = inventoryUI.addTool("Sharrë rrethore", "Vegla prerëse", 15);
        inventoryUI.addUnit(saw, "SAW-001");
        inventoryUI.showTools();

        title("2. Rezervimi online");
        String arben = bookingUI.registerCustomer("Arben", "Krasniqi", "arben@mail.com", "044111222");
        String reservation = bookingUI.reserve(arben, List.of(drill, saw), from, to);

        title("3. Rezervimi i dyfishtë nuk lejohet");
        String vesa = bookingUI.registerCustomer("Vesa", "Berisha", "vesa@mail.com", "045333444");
        bookingUI.reserve(vesa, List.of(saw), LocalDate.of(2026, 12, 21), LocalDate.of(2026, 12, 23));

        title("4. Njësia në mirëmbajtje nuk është e disponueshme");
        String maintenance = inventoryUI.startMaintenance(drillUnit2, "Ndërrimi i karbonëve");
        bookingUI.reserve(vesa, List.of(drill), from, to);
        inventoryUI.completeMaintenance(maintenance);
        bookingUI.reserve(vesa, List.of(drill), from, to);

        title("5. Marrja e veglave (qiraja)");
        String rental = rentalUI.pickUp(reservation, from);
        bookingUI.show(reservation);
        System.out.println("   (Modeli State: rezervimi në gjendjen ACTIVE nuk lejon anulim)");
        bookingUI.cancel(reservation);

        title("6. Kthimi: trapani në kohë, sharra me vonesë dhe e dëmtuar");
        rentalUI.returnItem(rental, reservation + "/1", false, to);
        rentalUI.showStatus(rental);
        String invoice = rentalUI.returnItem(rental, reservation + "/2", true, to.plusDays(2));
        inventoryUI.showOpenMaintenances();
        bookingUI.show(reservation);

        title("7. Fatura dhe pagesat (Strategy: " + billingService.currentLateFeePolicy() + ")");
        billingUI.showInvoice(invoice);
        billingUI.pay(invoice, 50, PaymentMethod.CASH);
        billingUI.pay(invoice, 500, PaymentMethod.CARD);
        billingUI.pay(invoice, billingService.getInvoice(invoice).remaining(), PaymentMethod.CARD);
        billingUI.showInvoice(invoice);
    }

    private static void title(String text) {
        System.out.println();
        System.out.println("=== " + text + " ===");
    }
}

package java.assiment;
import java.util.*;
class BillingService {
    private List<Invoice> invoices = new ArrayList<>();
    private int invoiceCounter = 1000;
    private double totalRevenue = 0;

    // Method overloading
    public Invoice generateInvoice(Subscriber sub) {
        return generateInvoice(sub, false, 0.0);
    }

    public Invoice generateInvoice(Subscriber sub, boolean proration, double discountPercent) {
        double baseAmount = sub.getCurrentPlan().computeAmount();
        if (proration) baseAmount *= 0.5; // Example proration
        if (discountPercent > 0) baseAmount -= (baseAmount * discountPercent / 100);

        Invoice invoice = new Invoice(invoiceCounter++, sub.getId(), baseAmount, getDueDate());
        invoices.add(invoice);
        return invoice;
    }

    private Date getDueDate() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DATE, 30);
        return cal.getTime();
    }

    public void recordPayment(int invoiceNo) {
        for (Invoice inv : invoices) {
            if (inv.getInvoiceNo() == invoiceNo && inv.getState().equals("Unpaid")) {
                inv.markPaid();
                totalRevenue += inv.getAmount();
                break;
            }
        }
    }

    public void showRevenueReport() {
        System.out.println("Total Revenue Collected: $" + totalRevenue);
    }

    public void showOverdueInvoices() {
        Date today = new Date();
        System.out.println("Overdue Invoices:");
        for (Invoice inv : invoices) {
            if (inv.getDueDate().before(today) && inv.getState().equals("Unpaid")) {
                inv.setState("Overdue");
                System.out.println(inv);
            }
        }
    }

    public void listInvoices() {
        for (Invoice inv : invoices) {
            System.out.println(inv);
        }
    }
}

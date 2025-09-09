package java.assiment;

public class BillingAppMain {
    public static void main(String[] args) {
        BillingService billingService = new BillingService();

        // Create Plans
        Plan monthly = new MonthlyPlan(1, "Basic Monthly", 20.0, "Email Support", 7);
        Plan annual = new AnnualPlan(2, "Premium Annual", 15.0, "Priority Support + Analytics", 14);

        // Create Subscribers
        Subscriber s1 = new Subscriber(101, "Alice", "alice@example.com", monthly);
        Subscriber s2 = new Subscriber(102, "Bob", "bob@example.com", annual);

        System.out.println("\n--- Subscribers ---");
        System.out.println(s1);
        System.out.println(s2);

        // Generate Invoices
        Invoice inv1 = billingService.generateInvoice(s1);
        Invoice inv2 = billingService.generateInvoice(s2, true, 10); // proration + discount

        System.out.println("\n--- Invoices Generated ---");
        billingService.listInvoices();

        // Record Payments
        billingService.recordPayment(inv1.getInvoiceNo());

        System.out.println("\n--- After Payment ---");
        billingService.listInvoices();

        // Show Reports
        billingService.showRevenueReport();
        billingService.showOverdueInvoices();
    }
}

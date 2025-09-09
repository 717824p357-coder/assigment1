package java.assiment;
import java.util.*;
class Invoice {
    private int invoiceNo;
    private int subscriberId;
    private double amount;
    private Date dueDate;
    private String state; // Paid, Unpaid, Overdue

    public Invoice(int invoiceNo, int subscriberId, double amount, Date dueDate) {
        this.invoiceNo = invoiceNo;
        this.subscriberId = subscriberId;
        this.amount = amount;
        this.dueDate = dueDate;
        this.state = "Unpaid";
    }

    public int getInvoiceNo() { return invoiceNo; }
    public int getSubscriberId() { return subscriberId; }
    public double getAmount() { return amount; }
    public Date getDueDate() { return dueDate; }
    public String getState() { return state; }

    public void setState(String state) { this.state = state; }

    public void markPaid() { this.state = "Paid"; }

    @Override
    public String toString() {
        return "Invoice#" + invoiceNo + " | SubscriberID: " + subscriberId +
                " | Amount: $" + amount + " | Due: " + dueDate + " | State: " + state;
    }
}
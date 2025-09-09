package java.assiment;

abstract class Plan {
    protected int planId;
    protected String name;
    protected double monthlyPrice;
    protected String features;
    protected int trialDays;

    public Plan(int planId, String name, double monthlyPrice, String features, int trialDays) {
        this.planId = planId;
        this.name = name;
        this.monthlyPrice = monthlyPrice;
        this.features = features;
        this.trialDays = trialDays;
    }

    public int getPlanId() { return planId; }
    public String getName() { return name; }
    public double getMonthlyPrice() { return monthlyPrice; }
    public String getFeatures() { return features; }
    public int getTrialDays() { return trialDays; }

    public void setMonthlyPrice(double monthlyPrice) { this.monthlyPrice = monthlyPrice; }

    // Overridden in subclasses
    public abstract double computeAmount();

    @Override
    public String toString() {
        return name + " - $" + monthlyPrice + "/mo Features: " + features;
    }
}

class MonthlyPlan extends Plan {
    public MonthlyPlan(int planId, String name, double monthlyPrice, String features, int trialDays) {
        super(planId, name, monthlyPrice, features, trialDays);
    }

    @Override
    public double computeAmount() {
        return monthlyPrice; // Normal monthly rate
    }
}

class AnnualPlan extends Plan {
    public AnnualPlan(int planId, String name, double monthlyPrice, String features, int trialDays) {
        super(planId, name, monthlyPrice, features, trialDays);
    }

    @Override
    public double computeAmount() {
        return monthlyPrice * 12 * 0.9; // Annual discount (10%)
    }
}

package java.assiment;

class Subscriber {
    private int id;
    private String name;
    private String email;
    private Plan currentPlan;
    private String status; // Active, Inactive

    public Subscriber(int id, String name, String email, Plan currentPlan) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.currentPlan = currentPlan;
        this.status = "Active";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Plan getCurrentPlan() { return currentPlan; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public void subscribe(Plan plan) {
        this.currentPlan = plan;
        this.status = "Active";
    }

    public void changePlan(Plan newPlan) {
        this.currentPlan = newPlan;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + email + " | Plan: " + currentPlan.getName() + " | Status: " + status;
    }
}

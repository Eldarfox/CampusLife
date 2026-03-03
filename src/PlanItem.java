public abstract class PlanItem {

    protected String title;
    protected int estimatedHours;
    protected int daysUntilDue;
    protected boolean completed;

    public PlanItem(String title, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public void markCompleted() {
        completed = true;
    }

    public boolean isCompleted() {
        return completed;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public abstract int calculateUrgency();

    public abstract String getDetails();
}
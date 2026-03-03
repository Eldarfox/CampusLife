public class ClubEvent extends PlanItem {

    public ClubEvent(String title, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
    }

    @Override
    public int calculateUrgency() {
        if (completed) return 0;
        return daysUntil <= 1 ? 10 : 3;
    }

    @Override
    public String getDetails() {
        return "[Club Event] " + title +
                " | Happens in: " + daysUntil + " days";
    }
}
public class ExamPreparation extends PlanItem {

    public ExamPreparation(String title, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
    }

    @Override
    public int calculateUrgency() {
        if (completed) return 0;
        return (10 - daysUntil) + estimatedHours;
    }

    @Override
    public String getDetails() {
        return "[Exam Prep] " + title +
                " | Study hours: " + estimatedHours +
                " | Urgency: " + calculateUrgency();
    }
}
public class ExamPreparation extends PlanItem {

    private Course course;

    public ExamPreparation(String title, Course course, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
        this.course = course;
    }

    @Override
    public int calculateUrgency() {
        if (completed) return 0;
        return (10 - daysUntilDue) + estimatedHours;
    }

    @Override
    public String getDetails() {
        return "ExamPreparation{title='" + title +
                "', course='" + course.getName() +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed +
                ", urgency=" + calculateUrgency() +
                "}";
    }
}
public class AssignmentTask extends PlanItem {

    private Course course;

    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        super(title, estimatedHours, daysUntilDue);
        this.course = course;
    }

    public Course getCourse() {
        return course;
    }

    @Override
    public int calculateUrgency() {
        if (completed) return 0;
        return Math.max(0, 10 - daysUntilDue);
    }

    @Override
    public String getDetails() {
        return "AssignmentTask{title='" + title +
                "', course='" + course.getName() +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntilDue +
                ", completed=" + completed +
                ", urgency=" + calculateUrgency() +
                "}";
    }
}
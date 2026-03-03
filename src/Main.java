import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Course oop = new Course("OOP", "Miss Ajar", 6);
        Course math = new Course("Math", "MR HUSEIN", 5);

        List<PlanItem> planner = new ArrayList<>();

        planner.add(new AssignmentTask("Lab 2", oop, 3, 1));
        planner.add(new AssignmentTask("Homework 5", math, 2, 4));
        planner.add(new ExamPreparation("Midterm Prep", oop, 10, 3));

        planner.get(1).markCompleted();

        System.out.println("----- ALL ITEMS -----");

        for (PlanItem item : planner) {
            System.out.println(item.getDetails());
        }

        int totalHours = 0;
        for (PlanItem item : planner) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
        }

        System.out.println("\nTotal remaining hours: " + totalHours);
        PlanItem mostUrgent = planner.get(0);

        for (PlanItem item : planner) {
            if (item.calculateUrgency() > mostUrgent.calculateUrgency()) {
                mostUrgent = item;
            }
        }

        System.out.println("\nMost urgent item:");
        System.out.println(mostUrgent.getDetails());
    }
}
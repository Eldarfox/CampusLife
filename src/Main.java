import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<PlanItem> items = new ArrayList<>();

        items.add(new Assignment("Math Homework", 2, 3));
        items.add(new ExamPreparation("Calculus Midterm", 5, 10));
        items.add(new ClubEvent("Debate Club", 1, 2));

        items.get(0).markCompleted();

        System.out.println("---- All Plan Items ----");
        for (PlanItem item : items) {
            System.out.println(item.getDetails());
        }

        int totalHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
        }

        System.out.println("\nTotal Remaining Hours: " + totalHours);

        PlanItem mostUrgent = items.get(0);
        for (PlanItem item : items) {
            if (item.calculateUrgency() > mostUrgent.calculateUrgency()) {
                mostUrgent = item;
            }
        }

        System.out.println("Most Urgent: " + mostUrgent.getDetails());
    }
}
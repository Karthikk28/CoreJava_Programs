package Oops;
import java.util.*;

enum State {
    PENDING,
    IN_REVIEW,
    APPROVED,
    REJECTED,
    ESCALATED
}

public class TaskApprovals {

    public static void main(String[] args) {

        String userRole = "manager";
        int rejectionCount = 0;

        List<String> history = new ArrayList<>();

        State currentState = State.PENDING;

        System.out.println("Workflow----------------");

        outerLoop:
        while (true) {

            switch (currentState) {

                case PENDING:
                    history.add("State: PENDING");
                    System.out.println("Task is in PENDING state...........");

                    if (userRole.equalsIgnoreCase("admin")) {
                        System.out.println("Admin bypassing review step............");
                        currentState = State.APPROVED;
                        continue;
                    }
                    currentState = State.IN_REVIEW;
                    continue;

                case IN_REVIEW:
                    history.add("State: IN_REVIEW");
                    System.out.println("Task is under REVIEW...");

                    for (int check = 1; check <= 2; check++) {
                        System.out.println("  Performing check " + check);

                        boolean passed = new Random().nextBoolean();

                        if (!passed) {
                            System.out.println("  Check failed!");
                            currentState = State.REJECTED;
                            break; 
                        }
                    }

                    if (currentState == State.REJECTED) {
                        continue; 
                    }

                    currentState = State.APPROVED;
                    continue;

                case APPROVED:
                    history.add("State: APPROVED");
                    System.out.println("Task APPROVED successfully!");
                    break outerLoop; 

                case REJECTED:
                    history.add("State: REJECTED");
                    System.out.println("Task was REJECTED!");

                    rejectionCount++;

                    if (rejectionCount >= 2) {
                        System.out.println("Multiple rejections! Escalating...");
                        currentState = State.ESCALATED;
                        continue;
                    }

                    System.out.println("Sending back to PENDING state...");
                    currentState = State.PENDING;
                    continue;

                case ESCALATED:
                    history.add("State: ESCALATED");
                    System.out.println("Task ESCALATED to higher authority!");
                    break outerLoop; 
            }
        }
        System.out.println("-------- WORKFLOW HISTORY----------");
        for (String h : history) {
            System.out.println(h);
        }
      
    }
}

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static GradeTracker tracker = new GradeTracker();

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("    Student Grade Tracker");
        System.out.println("================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGrade();
                case 3 -> viewAllStudents();
                case 4 -> viewDetailedReport();
                case 5 -> tracker.printSummaryReport();
                case 6 -> removeStudent();
                case 7 -> {
                    System.out.println("\nGoodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("----------------------------------------");
        System.out.println("  1. Add a new student");
        System.out.println("  2. Add grade to a student");
        System.out.println("  3. View all students");
        System.out.println("  4. View detailed student report");
        System.out.println("  5. View class summary report");
        System.out.println("  6. Remove a student");
        System.out.println("  7. Exit");
        System.out.println("----------------------------------------");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        if (tracker.findStudent(name) != null) {
            System.out.println("A student with that name already exists.");
            return;
        }

        tracker.addStudent(name);
        System.out.println("Student \"" + name + "\" added successfully.");
    }

    private static void addGrade() {
        if (tracker.getStudentCount() == 0) {
            System.out.println("No students available. Add a student first.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        Student student = tracker.findStudent(name);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter subject name: ");
        String subject = scanner.nextLine().trim();
        if (subject.isEmpty()) {
            System.out.println("Subject cannot be empty.");
            return;
        }

        double score = readDouble("Enter score (0-100): ");
        if (score < 0 || score > 100) {
            System.out.println("Score must be between 0 and 100.");
            return;
        }

        student.addScore(subject, score);
        System.out.println("Grade added: " + subject + " = " + score);
    }

    private static void viewAllStudents() {
        if (tracker.getStudentCount() == 0) {
            System.out.println("No students recorded yet.");
            return;
        }

        System.out.println("\n--- All Students ---");
        for (Student s : tracker.getAllStudents()) {
            System.out.println("  " + s.getName() + " (" + s.getScores().size() + " grades, avg: " + String.format("%.1f", s.getAverage()) + ")");
        }
        System.out.println();
    }

    private static void viewDetailedReport() {
        if (tracker.getStudentCount() == 0) {
            System.out.println("No students recorded yet.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        Student student = tracker.findStudent(name);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\n" + student.toString());
    }

    private static void removeStudent() {
        if (tracker.getStudentCount() == 0) {
            System.out.println("No students to remove.");
            return;
        }

        System.out.print("Enter student name to remove: ");
        String name = scanner.nextLine().trim();

        if (tracker.removeStudent(name)) {
            System.out.println("Student \"" + name + "\" removed.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}

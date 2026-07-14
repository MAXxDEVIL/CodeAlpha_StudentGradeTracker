import java.util.ArrayList;

public class GradeTracker {
    private ArrayList<Student> students;

    public GradeTracker() {
        students = new ArrayList<>();
    }

    public void addStudent(String name) {
        students.add(new Student(name));
    }

    public Student findStudent(String name) {
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(name)) {
                return s;
            }
        }
        return null;
    }

    public boolean removeStudent(String name) {
        Student student = findStudent(name);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    public int getStudentCount() {
        return students.size();
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public void printSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("\n  No students recorded yet.\n");
            return;
        }

        System.out.println("\n========================================================");
        System.out.println("               CLASS SUMMARY REPORT");
        System.out.println("========================================================");
        System.out.printf("  %-20s %-10s %-10s %-10s %-10s\n",
                "Student", "Average", "Highest", "Lowest", "Subjects");
        System.out.println("  " + "-".repeat(60));

        double classTotal = 0.0;
        double overallHighest = Double.MIN_VALUE;
        double overallLowest = Double.MAX_VALUE;
        String highestStudent = "";
        String lowestStudent = "";

        for (Student s : students) {
            double avg = s.getAverage();
            double high = s.getHighest();
            double low = s.getLowest();

            System.out.printf("  %-20s %-10.1f %-10.1f %-10.1f %-10d\n",
                    s.getName(), avg, high, low, s.getScores().size());

            classTotal += avg;

            if (high > overallHighest) {
                overallHighest = high;
                highestStudent = s.getName();
            }
            if (low < overallLowest) {
                overallLowest = low;
                lowestStudent = s.getName();
            }
        }

        double classAverage = classTotal / students.size();

        System.out.println("  " + "-".repeat(60));
        System.out.printf("\n  Total Students:      %d\n", students.size());
        System.out.printf("  Class Average:       %.1f\n", classAverage);
        System.out.printf("  Highest Score:       %.1f (%s)\n", overallHighest, highestStudent);
        System.out.printf("  Lowest Score:        %.1f (%s)\n", overallLowest, lowestStudent);
        System.out.println("========================================================\n");
    }
}

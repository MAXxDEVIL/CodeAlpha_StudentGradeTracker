import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<String> subjectNames;
    private ArrayList<Double> scores;

    public Student(String name) {
        this.name = name;
        this.subjectNames = new ArrayList<>();
        this.scores = new ArrayList<>();
    }

    public void addScore(String subject, double score) {
        subjectNames.add(subject);
        scores.add(score);
    }

    public String getName() {
        return name;
    }

    public ArrayList<Double> getScores() {
        return scores;
    }

    public ArrayList<String> getSubjectNames() {
        return subjectNames;
    }

    public double getAverage() {
        if (scores.isEmpty()) return 0.0;
        double sum = 0.0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.size();
    }

    public double getHighest() {
        if (scores.isEmpty()) return 0.0;
        double max = scores.get(0);
        for (double s : scores) {
            if (s > max) max = s;
        }
        return max;
    }

    public double getLowest() {
        if (scores.isEmpty()) return 0.0;
        double min = scores.get(0);
        for (double s : scores) {
            if (s < min) min = s;
        }
        return min;
    }

    public String toString() {
        if (scores.isEmpty()) {
            return name + " — No grades recorded.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Student: ").append(name).append("\n");
        sb.append(String.format("  %-20s %s\n", "Subject", "Score"));
        sb.append("  ").append("-".repeat(30)).append("\n");
        for (int i = 0; i < subjectNames.size(); i++) {
            sb.append(String.format("  %-20s %.1f\n", subjectNames.get(i), scores.get(i)));
        }
        sb.append("  ").append("-".repeat(30)).append("\n");
        sb.append(String.format("  %-20s %.1f\n", "Average", getAverage()));
        sb.append(String.format("  %-20s %.1f\n", "Highest", getHighest()));
        sb.append(String.format("  %-20s %.1f\n", "Lowest", getLowest()));
        return sb.toString();
    }
}

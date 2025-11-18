import java.util.Arrays;

public class Student {
    private String name;
    private String studentId;
    private double[] grades;
    private static final double PASS_PERCENTAGE = 50.0;

    public Student(String name, String studentId, double[] grades) {
        this.name = name;
        this.studentId = studentId;
        this.grades = grades;
    }

    public double calculateAverage() {
        double total = 0;
        for (double grade : grades) {
            total += grade;
        }
        return grades.length > 0 ? total / grades.length : 0;
    }

    public void displayGrades() {
        System.out.println("Grades: " + Arrays.toString(grades));
    }

    public boolean hasPassed() {
        return calculateAverage() >= PASS_PERCENTAGE;
    }

    // Getters
    public String getName() {
        return name;
    }
    public String getLetterGrade() {
        double avg = calculateAverage();

        if (avg >= 90) return "A";
        else if (avg >= 80) return "B";
        else if (avg >= 70) return "C";
        else if (avg >= 60) return "D";
        else return "F";
    }
    public String getStudentId() {
        return studentId;
    }

    public double[] getGrades() {
        return grades;
    }

    @Override
    public String toString() {
        return "Student: " + name + " | ID: " + studentId +
                " | Grades: " + Arrays.toString(grades) +
                " | Average: " + String.format("%.2f", calculateAverage()) +
                " | Grade: " + getLetterGrade() +
                " | Status: " + (hasPassed() ? "Passed" : "Failed");
    }
}

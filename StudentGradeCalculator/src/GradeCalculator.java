import java.util.ArrayList;
import java.util.List;

public class GradeCalculator {
    private List<Student> students;

    public GradeCalculator() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public double calculateClassAverage() {
        if (students.isEmpty()) return 0;

        double sum = 0;
        for (Student student : students) {
            sum += student.calculateAverage();
        }
        return sum / students.size();
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students recorded.");
            return;
        }
        for (Student student : students) {
            System.out.println(student.toString());
        }
    }

    public List<Student> getStudents() {
        return students;
    }
}

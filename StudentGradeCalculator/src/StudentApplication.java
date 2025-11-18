import java.util.Scanner;

public class StudentApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GradeCalculator gc = new GradeCalculator();

        while (true) {
            System.out.println("\nEnter 1 to calculate average for one student,");
            System.out.println("Enter 2 to calculate average for many students,");
            System.out.println("Enter 0 to exit.");
            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter the number of grades:");
                    int numGrades = input.nextInt();
                    gc.addStudent(captureStudentDetails(input, numGrades));
                    gc.displayAllStudents();
                    break;

                case 2:
                    System.out.println("Enter number of students:");
                    int numStudents = input.nextInt();
                    System.out.println("Enter the number of grades per student:");
                    int gradesPerStudent = input.nextInt();

                    for (int i = 0; i < numStudents; i++) {
                        System.out.println("\nCapturing details for student " + (i + 1));
                        gc.addStudent(captureStudentDetails(input, gradesPerStudent));
                    }
                    gc.displayAllStudents();
                    System.out.printf("Class average: %.2f%n", gc.calculateClassAverage());
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please enter 0, 1, or 2.");
            }
        }
    }

    public static boolean validateStudentGrade(double grade) {
        return grade >= 0 && grade <= 100;
    }

    public static boolean validateStudentNumber(String studentNumber) {
        return studentNumber.length() == 9;
    }

    public static Student captureStudentDetails(Scanner input, int numberOfGrades) {
        String studentID;
        while (true) {
            System.out.println("Enter student ID (9 characters):");
            studentID = input.next();
            if (validateStudentNumber(studentID)) break;
            System.out.println("Invalid ID. Try again.");
        }

        System.out.println("Enter student name:");
        String studentName = input.next();

        double[] gradesArray = new double[numberOfGrades];
        for (int i = 0; i < gradesArray.length; i++) {
            while (true) {
                System.out.println("Enter grade " + (i + 1) + ":");
                double grade = input.nextDouble();
                if (validateStudentGrade(grade)) {
                    gradesArray[i] = grade;
                    break;
                } else {
                    System.out.println("Invalid grade. Must be between 0 and 100.");
                }
            }
        }

        return new Student(studentName, studentID, gradesArray);
    }
}

import java.util.Scanner;

public class Gradebook {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Number of students and exams
        int students = 3;
        int exams = 3;

        // Arrays
        String[] names = new String[students];
        double[][] grades = new double[students][exams];

        // Enter student names and grades
        System.out.println("===== STUDENT GRADEBOOK =====");

        for (int i = 0; i < students; i++) {

            System.out.print("\nEnter student name: ");
            names[i] = input.nextLine();

            for (int j = 0; j < exams; j++) {

                System.out.print("Enter grade for Exam " + (j + 1) + ": ");
                grades[i][j] = input.nextDouble();

            }

            input.nextLine();
        }

        // Display gradebook
        System.out.println("\n========== GRADEBOOK ==========");

        System.out.printf("%-15s %-10s %-10s %-10s %-10s%n",
                "Student", "Exam 1", "Exam 2", "Exam 3", "Average");

        for (int i = 0; i < students; i++) {

            double total = 0;

            System.out.printf("%-15s", names[i]);

            for (int j = 0; j < exams; j++) {

                System.out.printf("%-10.2f", grades[i][j]);

                total += grades[i][j];
            }

            double average = total / exams;

            System.out.printf("%-10.2f%n", average);
        }

        System.out.println("===============================");

        input.close();
    }
}
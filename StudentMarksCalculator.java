import java.util.Scanner;
import java.util.InputMismatchException;

public class StudentMarksCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your student name: ");
            String name = scanner.nextLine();

            System.out.print("Enter mark 1: ");
            int mark1 = scanner.nextInt();
            // validate the input
            // if the input is not a number, print "Invalid input"
            // if(mark1 < 0 || mark1 > 100) {
            // System.out.println("Invalid input");
            // return;
            // }

            System.out.print("Enter mark 2: ");
            int mark2 = scanner.nextInt();
            // validate the input
            // if the input is not a number, print "Invalid input"
            // if(mark2 < 0 || mark2 > 100) {
            // System.out.println("Invalid input");
            // return;
            // }

            System.out.print("Enter mark 3: ");
            int mark3 = scanner.nextInt();

            // validate the input (show which mark is invalid)
            StringBuilder invalidMarks = new StringBuilder();
            boolean hasInvalid = false;

            if (mark1 < 0 || mark1 > 100) {
                invalidMarks.append("mark 1 = ").append(mark1);
                hasInvalid = true;
            }
            if (mark2 < 0 || mark2 > 100) {
                if (hasInvalid)
                    invalidMarks.append(", ");
                invalidMarks.append("mark 2 = ").append(mark2);
                hasInvalid = true;
            }
            if (mark3 < 0 || mark3 > 100) {
                if (hasInvalid)
                    invalidMarks.append(", ");
                invalidMarks.append("mark 3 = ").append(mark3);
                hasInvalid = true;
            }

            if (hasInvalid) {
                System.out.println("Invalid input (0-100 only): " + invalidMarks);
                return;
            }

            // System.out.print("Enter mark 4: ");
            // int mark4 = scanner.nextInt();

            // System.out.print("Enter mark 5: ");
            // int mark5 = scanner.nextInt();

            int total = mark1 + mark2 + mark3;
            double average = total / 3.0;

            String grade = "";
            if (average >= 85) {
                grade = "Distinction";
            } else if (average >= 70) {
                grade = "Merit";
            } else if (average >= 60) {
                grade = "Credit";
            } else if (average >= 50) {
                grade = "Pass";
            } else {
                grade = "Fail";
            }

            System.out.println("\n--- Result ---");
            System.out.println("Student name: " + name);
            System.out.println("Total marks: " + total);
            // System.out.println("Average marks: " + average);
            System.out.printf("Average marks: %.2f%n", average);
            System.out.println("Grade: " + grade);
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter numbers only.");
        }
    }
}

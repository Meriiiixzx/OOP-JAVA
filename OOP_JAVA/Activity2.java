import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Activity2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            FileWriter writer = new FileWriter("students.txt");

            for (int i = 1; i <= 2; i++) {

                System.out.println("Student " + i);

                System.out.print("Enter name: ");
                String name = scanner.nextLine();

                int grade = 0;

                try {
                    System.out.print("Enter grade: ");
                    grade = scanner.nextInt();
                    scanner.nextLine(); // clear buffer
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Grade must be a number.");
                    scanner.nextLine(); // clear wrong input
                    grade = 0; // default value
                }

                String status;

                if (grade >= 75) {
                    status = "Passed";
                } else {
                    status = "Failed";
                }

                writer.write("Name: " + name + "\n");
                writer.write("Grade: " + grade + "\n");
                writer.write("Status: " + status + "\n");
                writer.write("------------------------\n");
            }

            writer.close();
            System.out.println("\nData successfully saved to file!");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }

        scanner.close();
    }
}
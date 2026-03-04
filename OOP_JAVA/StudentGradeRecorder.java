import java.util.Scanner;

public class StudentGradeRecorder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter number of students: ");
            int numStudents = sc.nextInt();

            int passed = 0;
            int failed = 0;
            double totalGrades = 0;

            for (int i = 1; i <= numStudents; i++) {
                System.out.print("Enter grade of student " + i + ": ");
                double grade = sc.nextDouble();

                totalGrades += grade;

                if (grade >= 75) {
                    System.out.println("Status: Passed");
                    passed++;
                } else {
                    System.out.println("Status: Failed");
                    failed++;
                }
            }

            double average = totalGrades / numStudents;

            System.out.println("---------------------");
            System.out.println("Total Passed: " + passed);
            System.out.println("Total Failed: " + failed);
            System.out.println("Average Grade: " + average);

            System.out.print("\nDo you want to enter another batch? (yes/no): ");
            choice = sc.next();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Program Ended.");
        sc.close();
    }
}
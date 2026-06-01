import java.util.Scanner;

public class Gradecalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, total = 0;
        double average;
        char grade;

        System.out.print("Enter number of subjects: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter marks of subject " + i + ": ");
            int marks = sc.nextInt();
            total = total + marks;
        }
        average = (double) total / n;

        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 60)
            grade = 'C';
        else if (average >= 40)
            grade = 'D';
        else
            grade = 'F';

        System.out.println("\nTotal Marks = " + total);
        System.out.println("Average Percentage = " + average + "%");
        System.out.println("Grade = " + grade);

        sc.close();
    }
}

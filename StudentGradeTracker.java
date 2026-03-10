/*
Project: Student Grade Tracker
Language: Java
Description: Calculates average, highest, lowest and grades.
 */
import java.util.Scanner;
public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n------Student Grade Tracker------");
        System.out.print("Enter number of Students: ");
        int n = scanner.nextInt();

        int[] marks = new int[n];

        int sum = 0;
        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();

            sum += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
            }
            if (marks[i] < lowest) {
                lowest = marks[i];
            }
        }

        double average = (double) sum / n;

        System.out.println("\n-----Student Report-----");

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i] + " Garde: " + calculateGrade(marks[i]));
        }

        System.out.println("\nAverage Marks: = " + average);
        System.out.println("Highest marks = " + highest);
        System.out.println("Lowest Marks= " + lowest);

        scanner.close();
    }

    public static String calculateGrade(int marks) {

        if (marks >= 90) {
            return "A";
        } else if (marks >= 80) {
            return "B";
        } else if (marks >= 70) {
            return "C";
        } else if (marks >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}

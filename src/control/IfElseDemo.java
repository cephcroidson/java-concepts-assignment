package control;

public class IfElseDemo {

    public static void main(String[] args) {

        int marks = 75;
        int age = 20;

        System.out.println("===== IF Statement =====");

        if (marks >= 50) {
            System.out.println("You passed the exam.");
        }

        System.out.println("\n===== IF ELSE Statement =====");

        if (age >= 18) {
            System.out.println("You are an adult.");
        } else {
            System.out.println("You are a minor.");
        }

        System.out.println("\n===== IF ELSE IF Statement =====");

        if (marks >= 80) {
            System.out.println("Grade A");
        } else if (marks >= 70) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else if (marks >= 50) {
            System.out.println("Grade D");
        } else {
            System.out.println("Fail");
        }
    }
}
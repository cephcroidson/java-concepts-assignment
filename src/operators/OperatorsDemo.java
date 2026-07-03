package operators;

public class OperatorsDemo {

    public static void main(String[] args) {

        int num1 = 20;
        int num2 = 10;
        System.out.println("===== Arithmetic Operators =====");

        System.out.println("Addition: " + (num1 + num2));
        System.out.println("Subtraction: " + (num1 - num2));
        System.out.println("Multiplication: " + (num1 * num2));
        System.out.println("Division: " + (num1 / num2));
        System.out.println("Modulus: " + (num1 % num2));
        System.out.println("\n===== Relational Operators =====");

        System.out.println(num1 == num2);
        System.out.println(num1 != num2);
        System.out.println(num1 > num2);
        System.out.println(num1 < num2);
        System.out.println(num1 >= num2);
        System.out.println(num1 <= num2);

        System.out.println("\n===== Logical Operators =====");

        boolean x = true;
        boolean y = false;

        System.out.println("x && y = " + (x && y));
        System.out.println("x || y = " + (x || y));
        System.out.println("!x = " + (!x));
        System.out.println("!y = " + (!y));

    }
}
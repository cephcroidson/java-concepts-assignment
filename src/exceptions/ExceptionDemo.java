package exceptions;

public class ExceptionDemo {

    public static void main(String[] args) {

        System.out.println("===== TRY CATCH FINALLY =====");

        try {

            int number = 10;
            int result = number / 0;

            System.out.println(result);

        } catch (ArithmeticException e) {

            System.out.println("Error: Cannot divide by zero.");

        } finally {

            System.out.println("Finally block always executes.");

        }

    }

}
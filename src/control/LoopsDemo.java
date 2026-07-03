
package control;

public class LoopsDemo {

    public static void main(String[] args) {

        System.out.println("===== FOR LOOP =====");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }


        System.out.println("\n===== WHILE LOOP =====");

        int number = 1;

        while (number <= 5) {
            System.out.println(number);
            number++;
        }
        System.out.println("\n===== DO WHILE LOOP =====");

        int count = 1;

        do {
            System.out.println(count);
            count++;
        } while (count <= 5);

        System.out.println("\n===== BREAK Statement =====");

        for (int i = 1; i <= 10; i++) {

            if (i == 6) {
                break;
            }

            System.out.println(i);
        }

        System.out.println("\n===== CONTINUE Statement =====");

        for (int i = 1; i <= 10; i++) {

            if (i == 6) {
                continue;
            }

            System.out.println(i);
        }
    }
}
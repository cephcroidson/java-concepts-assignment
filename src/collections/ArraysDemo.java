package collections;

public class ArraysDemo {

    public static void main(String[] args) {

        String[] students = {
                "Cephus",
                "John",
                "Mary",
                "James",
                "Alice"
        };

        System.out.println("===== ARRAY =====");

        for (String student : students) {
            System.out.println(student);
        }

        System.out.println();

        System.out.println("First Student: " + students[0]);


        students[1] = "Peter";

        System.out.println("\nAfter Updating:");

        for (String student : students) {
            System.out.println(student);
        }

        System.out.println("\nNumber of Students: " + students.length);
    }
}
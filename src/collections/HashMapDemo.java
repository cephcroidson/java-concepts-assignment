
package collections;

import java.util.HashMap;

public class HashMapDemo {

    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(1, "Cephus");
        students.put(2, "John");
        students.put(3, "Mary");
        students.put(4, "James");

        System.out.println("===== HASHMAP =====");

        System.out.println(students);

        System.out.println();

        System.out.println("Student with ID 2: "
                + students.get(2));

        students.put(3, "Alice");

        students.remove(4);

        System.out.println();

        System.out.println("Updated Map:");

        for (Integer key : students.keySet()) {

            System.out.println(key + " : "
                    + students.get(key));

        }

        System.out.println();

        System.out.println("Size: " + students.size());

    }

}
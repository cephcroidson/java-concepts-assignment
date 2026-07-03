
package collections;

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Orange");
        fruits.add("Banana");

        System.out.println("===== ARRAYLIST =====");

        System.out.println("Original List:");
        System.out.println(fruits);

        System.out.println("\nFirst Fruit: " + fruits.get(0));

        fruits.set(2, "Grapes");

        fruits.remove("Banana");
        System.out.println("\nUpdated List:");

        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        System.out.println("\nSize: " + fruits.size());
    }
}
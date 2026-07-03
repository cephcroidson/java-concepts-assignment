package collections;

import java.util.HashSet;

public class HashSetDemo {

    public static void main(String[] args) {

        HashSet<String> countries = new HashSet<>();

        countries.add("Kenya");
        countries.add("Uganda");
        countries.add("Tanzania");
        countries.add("Kenya"); // Duplicate

        System.out.println("===== HASHSET =====");

        for (String country : countries) {
            System.out.println(country);
        }

        System.out.println();

        System.out.println("Contains Kenya? "
                + countries.contains("Kenya"));

        System.out.println("Size: " + countries.size());

    }

}
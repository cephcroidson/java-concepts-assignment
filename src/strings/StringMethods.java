package strings;

public class StringMethods {

    public static void main(String[] args) {
        String firstName = "Cephus";
        String lastName = "Croidson";
        String sentence = " Java Programming ";
        String language = "Java";
        System.out.println("1. length()");
        System.out.println("Length of firstName: " + firstName.length());
        System.out.println("\n2. toUpperCase()");
        System.out.println(firstName.toUpperCase());
        System.out.println("\n3. toLowerCase()");
        System.out.println(lastName.toLowerCase());
        System.out.println("\n4. indexOf()");
        System.out.println("Index of 'P' : " + sentence.indexOf('P'));
        System.out.println("\n5. charAt()");
        System.out.println("Character at index 2: " + firstName.charAt(2));
        System.out.println("\n6. trim()");
        System.out.println("Before Trim: '" + sentence + "'");
        System.out.println("After Trim : '" + sentence.trim() + "'");
        System.out.println("\n7. concat()");
        String fullName = firstName.concat(" ").concat(lastName);
        System.out.println(fullName);
        System.out.println("\n8. substring()");
        System.out.println(language.substring(1));
        System.out.println(language.substring(1,3));
        System.out.println("\n9. split()");
        String fruits = "Apple,Mango,Orange,Grapes";
        String[] fruitArray = fruits.split(",");

        for(String fruit : fruitArray){
            System.out.println(fruit);
        }
        System.out.println("\n10. equals()");
        String password1 = "admin";
        String password2 = "admin";
        System.out.println(password1.equals(password2));
        System.out.println("\n11. contains()");
        System.out.println(sentence.contains("Programming"));
        System.out.println(sentence.contains("Python"));

    }
}
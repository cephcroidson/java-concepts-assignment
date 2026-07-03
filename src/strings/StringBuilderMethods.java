package strings;

public class StringBuilderMethods {

    public static void main(String[] args) {
        StringBuilder text = new StringBuilder("Java");
        System.out.println("1. append()");
        text.append(" Programming");
        System.out.println(text);
        System.out.println("\n2. insert()");
        text.insert(5, "Language ");
        System.out.println(text);
        System.out.println("\n3. replace()");
        text.replace(5, 13, "Coding ");
        System.out.println(text);
        System.out.println("\n4. delete()");
        text.delete(5, 12);
        System.out.println(text);
        System.out.println("\n5. reverse()");
        text.reverse();
        System.out.println(text);
        text.reverse();
        System.out.println("\n6. charAt()");
        System.out.println("Character at index 2: " + text.charAt(2));
        System.out.println("\n7. setCharAt()");
        text.setCharAt(0, 'j');
        System.out.println(text);
        System.out.println("\n8. substring()");
        System.out.println(text.substring(0, 4));
        System.out.println("\n9. deleteCharAt()");
        text.deleteCharAt(0);
        System.out.println(text);
        System.out.println("\n10. toString()");
        String normalString = text.toString();
        System.out.println(normalString);
    }
}
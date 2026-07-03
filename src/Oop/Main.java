package Oop;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== Classes and Objects =====");
        Person person = new Person("Cephus",22);
        person.display();

        System.out.println();

        System.out.println("===== Inheritance =====");
        Student student = new Student(
                "John",
                21,
                "Computer Science");

        student.displayStudent();

        System.out.println();

        System.out.println("===== Method Overriding =====");
        Animal animal = new Animal();
        animal.sound();

        Dog dog = new Dog();
        dog.sound();

        System.out.println();

        System.out.println("===== Abstraction =====");
        Shape circle = new Circle();
        circle.draw();

        System.out.println();

        System.out.println("===== Method Overloading =====");

        Calculator calc = new Calculator();

        System.out.println(calc.add(10,20));
        System.out.println(calc.add(10,20,30));
        System.out.println(calc.add(5.5,4.5));

    }

}

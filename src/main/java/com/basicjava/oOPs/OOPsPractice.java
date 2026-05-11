package com.basicjava.oOPs;

public class OOPsPractice {

    // 1. Encapsulation Example
    static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; }
    }

    // 2. Inheritance Example
    static class Animal {
        public void eat() {
            System.out.println("Animal is eating.");
        }
    }
    
    static class Dog extends Animal {
        public void bark() {
            System.out.println("Dog says: Woof! Woof!");
        }
    }

    // 3. Polymorphism Example
    static class Shape {
        public void draw() {
            System.out.println("Drawing a generic shape.");
        }
    }
    
    static class Circle extends Shape {
        @Override
        public void draw() {
            System.out.println("Drawing a beautiful Circle!");
        }
    }

    // 4. Abstraction Example
    abstract static class Vehicle {
        abstract void startEngine();
    }
    
    static class Car extends Vehicle {
        @Override
        void startEngine() {
            System.out.println("Car engine started: Vroom vroom!");
        }
    }

    // Method to run all 4 examples
    public static void runAllPractices() {
        System.out.println("--- 1. Encapsulation ---");
        Person person = new Person("John", 30);
        System.out.println("Initial Person: " + person.getName() + " is " + person.getAge() + " years old.");
        person.setAge(31); // Modifying via setter
        System.out.println("Updated Age: " + person.getAge());

        System.out.println("\n--- 2. Inheritance ---");
        Dog myDog = new Dog();
        myDog.eat();  // Inherited from Animal
        myDog.bark(); // Specific to Dog

        System.out.println("\n--- 3. Polymorphism ---");
        Shape myShape = new Circle(); // Reference of Shape, Object of Circle
        myShape.draw(); // Calls the overridden method in Circle

        System.out.println("\n--- 4. Abstraction ---");
        Vehicle myCar = new Car();
        myCar.startEngine(); // Calls the concrete implementation in Car
    }
}

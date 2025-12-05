/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihanpolimorfisme;

class Animal {
    public void speak() {
        System.out.println("Animal speaks...");
    }
}

class Dog extends Animal {
    @Override
    public void speak() {
        System.out.println("Dog: Guk guk guk!");
    }

    public void fetch() {
        System.out.println("Dog is fetching the ball");
    }
}

class Bird extends Animal {
    @Override
    public void speak() {
        System.out.println("Bird: Cukurukuk!");
    }
}

public class Latihan1 {
    public static void main(String[] args) {
        java.util.List<Animal> animals = new java.util.ArrayList<>();

        animals.add(new Dog());
        animals.add(new Bird());

        for (Animal animal : animals) {
            animal.speak();

            if (animal instanceof Dog) {
                ((Dog) animal).fetch();
            }

            System.out.println("-----------------");
        }
    }
}

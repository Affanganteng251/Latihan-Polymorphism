/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihanpolimorfisme;

abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

public class Latihan2 {
    public static void main(String[] args) {
        Circle c1 = new Circle(5);         // Circle 1
        Rectangle r = new Rectangle(4, 6); // Rectangle
        Circle c2 = new Circle(2);         // Circle 2

        java.util.List<Shape> shapes = new java.util.ArrayList<>();
        shapes.add(c1);
        shapes.add(r);
        shapes.add(c2);

        System.out.println("Area Circle 1 = " + c1.area());
        System.out.println("Area Rectangle = " + r.area());
        System.out.println("Area Circle 2 = " + c2.area());

        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.area();
        }

        System.out.println("Total Area = " + totalArea);
    }
}

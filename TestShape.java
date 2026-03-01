/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hirarki;

/**
 *
 * @author febianaafra
 */
public class TestShape {
    public static void main(String[] args) {
        
        System.out.println("=== Test Shape ===");
        Shape shape1 = new Shape();
        System.out.println(shape1);
        
        Shape shape2 = new Shape("blue", false);
        System.out.println(shape2);

        System.out.println("\n=== Test Circle ===");
        Circle circle1 = new Circle();
        System.out.println(circle1);
        
        Circle circle2 = new Circle(5.5, "yellow", true);
        System.out.println(circle2);
        System.out.println("Area: " + circle2.getArea());
        System.out.println("Perimeter: " + circle2.getPerimeter());

        System.out.println("\n=== Test Rectangle ===");
        Rectangle rect1 = new Rectangle(4.0, 6.0);
        System.out.println(rect1);
        System.out.println("Area: " + rect1.getArea());
        System.out.println("Perimeter: " + rect1.getPerimeter());

        System.out.println("\n=== Test Square ===");
        Square square1 = new Square(8.0);
        System.out.println(square1);
        
        square1.setSide(10.0);
        System.out.println("Setelah setSide(10.0): " + square1);
        
        square1.setWidth(15.0);  // harus mengubah length juga
        System.out.println("Setelah setWidth(15.0): " + square1);
        System.out.println("Side sekarang: " + square1.getSide());
    }
}
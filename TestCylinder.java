/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.w3_teknikpemrograman;

/**
 *
 * @author febianaafra
 */
public class TestCylinder {
    public static void main(String[] args) {

        System.out.println("=== Pengujian toString() pada Cylinder ===\n");

        // Cylinder default
        Cylinder c1 = new Cylinder();
        System.out.println("c1 → " + c1);


        // Cylinder dengan radius dan height
        Cylinder c2 = new Cylinder(4.5, 10.0);
        System.out.println("c2 → " + c2);

        // Cylinder semua parameter
        Cylinder c3 = new Cylinder(3.0, 12.0, "green");
        System.out.println("c3 → " + c3);

        System.out.println("\n=== Polymorphic behavior (referensi Circle) ===");
        Circle poly = new Cylinder(5.0, 8.0, "blue");
        System.out.println("poly (Circle ref → Cylinder obj) → " + poly);
        // Akan memanggil toString() dari Cylinder
   }
}
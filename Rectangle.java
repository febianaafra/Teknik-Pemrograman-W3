/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hirarki;

/**
 *
 * @author febianaafra
 */
public class Rectangle extends Shape {
    private double width = 1.0;
    private double length = 1.0;

    // Constructor tanpa parameter
    public Rectangle() {
        // nilai default diinisialisasi
    }

    // Constructor dengan width dan length
    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    // Constructor lengkap
    public Rectangle(double width, double length, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getArea() {
        return width * length;
    }

    public double getPerimeter() {
        return 2 * (width + length);
    }

    @Override
    public String toString() {
        return "Rectangle[" + super.toString() + ",width=" + width + ",length=" + length + "]";
    }
}
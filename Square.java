/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hirarki;

/**
 *
 * @author febianaafra
 */
public class Square extends Rectangle {

    // Constructor tanpa parameter
    public Square() {
        super();  // memanggil Rectangle() → width=1.0, length=1.0
    }

    // Constructor dengan side 
    public Square(double side) {
        super(side, side);
    }

    // Constructor lengkap
    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    // Method tambahan untuk kemudahan akses
    public double getSide() {
        return getWidth();  // atau getLength sama
    }

    public void setSide(double side) {
        setWidth(side);
        setLength(side);
    }

    // Override setter agar tetap persegi
    @Override
    public void setWidth(double width) {
        super.setWidth(width);
        super.setLength(width);  // sifat persegi
    }

    @Override
    public void setLength(double length) {
        super.setLength(length);
        super.setWidth(length);  // sifat persegi
    }

    @Override
    public String toString() {
        return "Square[" + super.toString() + "]";
    }
}
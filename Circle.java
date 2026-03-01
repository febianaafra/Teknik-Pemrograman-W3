/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.w3_teknikpemrograman;

/**
 * The Circle class models a circle with a radius and color.
 */
/**
 * The Circle class models a circle with a radius and color.
 */
/**
 * The Circle class models a circle with a radius and color.
 */
public class Circle {
    // private instance variables
    private double radius;
    private String color;

    // Constructors (overloaded)
    /** Constructs a Circle instance with default radius and color */
    public Circle() {
        radius = 1.0;
        color = "red";
    }

    /** Constructs a Circle instance with given radius and default color */
    public Circle(double radius) {
        this.radius = radius;
        color = "red";
    }

    /** Constructs a Circle instance with given radius and color */
    public Circle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }

    // Getters and Setters
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    /** Returns the area of this Circle instance */
    public double getArea() {
        return radius * radius * Math.PI;
    }

    /** Return a self-descriptive string */
    @Override
    public String toString() {
        return "Circle[radius=" + radius + ", color=" + color + "]";
    }
}
package com.solid.ocp.bad;

/**
 * BAD EXAMPLE: Violates Open/Closed Principle
 * 
 * Problem: Every time we need to add a new shape, we must modify this class.
 * This class is NOT closed for modification.
 */
public class AreaCalculator {
    
    public double calculateArea(Object shape) {
        if (shape instanceof Circle) {
            Circle circle = (Circle) shape;
            return Math.PI * circle.getRadius() * circle.getRadius();
        } else if (shape instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) shape;
            return rectangle.getWidth() * rectangle.getHeight();
        }
        // If we add Triangle, we need to modify this method again!
        return 0;
    }
}

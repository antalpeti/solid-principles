package com.solid.ocp.good;

/**
 * This calculator doesn't need to change when new shapes are added.
 */
public class AreaCalculator {
    
    public double calculateArea(Shape shape) {
        return shape.calculateArea();
    }
}

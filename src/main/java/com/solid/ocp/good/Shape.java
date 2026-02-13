package com.solid.ocp.good;

/**
 * GOOD EXAMPLE: Follows Open/Closed Principle
 * 
 * Using abstraction (interface), we can add new shapes without modifying
 * existing code. The class is open for extension but closed for modification.
 */
public interface Shape {
    double calculateArea();
}

package com.solid.lsp.good;

/**
 * GOOD EXAMPLE: Follows Liskov Substitution Principle
 * 
 * Use abstraction to define common behavior without making
 * Square inherit from Rectangle.
 */
public interface Shape {
    int getArea();
}

package com.solid.lsp.bad;

/**
 * This test demonstrates the LSP violation:
 * When we substitute Rectangle with Square, the expected behavior breaks.
 */
public class LspViolationDemo {
    
    public static void testRectangle(Rectangle rectangle) {
        rectangle.setWidth(5);
        rectangle.setHeight(4);
        
        // We expect area to be 20 (5 * 4)
        int expectedArea = 20;
        int actualArea = rectangle.getArea();
        
        System.out.println("Expected Area: " + expectedArea);
        System.out.println("Actual Area: " + actualArea);
        
        if (expectedArea != actualArea) {
            System.out.println("LSP VIOLATED! Square cannot substitute Rectangle properly.");
        }
    }
}

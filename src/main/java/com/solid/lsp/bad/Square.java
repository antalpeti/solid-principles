package com.solid.lsp.bad;

/**
 * Problem: A Square IS-A Rectangle mathematically, but this inheritance
 * violates LSP because Square changes the behavior of setWidth/setHeight.
 * 
 * If we substitute Rectangle with Square, the behavior breaks!
 */
public class Square extends Rectangle {
    
    @Override
    public void setWidth(int width) {
        this.width = width;
        this.height = width; // Square must have equal sides
    }

    @Override
    public void setHeight(int height) {
        this.width = height;
        this.height = height; // Square must have equal sides
    }
}

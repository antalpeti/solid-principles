package com.solid.lsp.good;

/**
 * Square is independent and doesn't inherit from Rectangle.
 * It has its own contract that it can fulfill properly.
 */
public class Square implements Shape {
    private int side;

    public Square(int side) {
        this.side = side;
    }

    public void setSide(int side) {
        this.side = side;
    }

    public int getSide() {
        return side;
    }

    @Override
    public int getArea() {
        return side * side;
    }
}

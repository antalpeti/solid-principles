package com.solid.isp.bad;

/**
 * BAD EXAMPLE: Violates Interface Segregation Principle
 * 
 * Problem: This "fat" interface forces all workers to implement methods
 * they might not need.
 */
public interface Worker {
    void work();
    void eat();
    void sleep();
}

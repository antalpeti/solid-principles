package com.solid.isp.bad;

/**
 * Problem: Robot doesn't eat or sleep, but is forced to implement
 * these methods because of the fat interface!
 */
public class RobotWorker implements Worker {
    
    @Override
    public void work() {
        System.out.println("Robot is working");
    }

    @Override
    public void eat() {
        // Robot doesn't eat! But forced to implement
        throw new UnsupportedOperationException("Robot doesn't eat");
    }

    @Override
    public void sleep() {
        // Robot doesn't sleep! But forced to implement
        throw new UnsupportedOperationException("Robot doesn't sleep");
    }
}

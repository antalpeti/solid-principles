package com.solid.isp.good;

/**
 * Robot only implements Workable because robots only work.
 * No need to implement unnecessary methods!
 */
public class RobotWorker implements Workable {
    
    @Override
    public void work() {
        System.out.println("Robot is working");
    }
}

package com.solid.isp.good;

/**
 * Human implements all interfaces because humans work, eat, and sleep.
 */
public class HumanWorker implements Workable, Eatable, Sleepable {
    
    @Override
    public void work() {
        System.out.println("Human is working");
    }

    @Override
    public void eat() {
        System.out.println("Human is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Human is sleeping");
    }
}

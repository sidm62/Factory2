package org.example.module63;

public class Pet {
    private double x;
    private  double y;
    private final int SIZE = 80;

    public Pet(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() {
        return x;
    }
    public  double getY() {
        return y;
    }
    public int getSize() {
        return SIZE;
    }


    public void moveTowards(double targetX, double targetY) {
        double dx = targetX - x;
        double dy = targetY - y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        if (distance > 1) { // prevents jitter
            double speed = 3; // adjust pet speed
            x += (dx / distance) * speed;
            y += (dy / distance) * speed;
        }
    }


    public boolean hasReached(double targetX, double targetY) {
        double dx = targetX - x;
        double dy = targetY - y;
        return Math.sqrt(dx * dx + dy * dy) < 5;
    }
}




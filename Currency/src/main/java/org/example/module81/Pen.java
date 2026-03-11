package org.example.module81;

public class Pen {
    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");
        private final String color;
        Color(String color) { this.color = color; };
        @Override public String toString() { return color; }
    }

    private Color currentColor;
    private boolean isCapon;

    public Pen(Color color) {
        this.currentColor = color;
        this.isCapon = true;
    }
    public void capOn() {
        isCapon = true;
    }
    public void capOff() {
        isCapon = false;
    }
    public void changeColor(Color newColor) {
        if (isCapon) {
            this.currentColor = newColor;
        } else {
            System.out.println("Cannot change color while pen is capoff.");
        }
    }
    public String draw() {
        if (isCapon) {
            return "";

        }
        return "Drawing " + currentColor.toString();
    }
}
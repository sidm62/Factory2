package org.example;

public class Water implements Tile {

    @Override
    public char getCharacter() {
        return 'W';
    }

    @Override
    public String gettype() {
        return "water";
    }

    @Override
    public void action() {

    }
}

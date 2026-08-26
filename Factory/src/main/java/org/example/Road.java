package org.example;

public class Road implements Tile {

    @Override
    public char getCharacter() {
        return 'R';
    }

    @Override
    public String gettype() {
        return "road";
    }

    @Override
    public void action() {

    }
}

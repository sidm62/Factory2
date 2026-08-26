package org.example;

public class Swamp implements Tile {

    @Override
    public char getCharacter() {
        return 'S';
    }

    @Override
    public String gettype() {
        return "swamp";
    }

    @Override
    public void action() {

    }
}

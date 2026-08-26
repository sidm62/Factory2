package org.example;

public class Building implements Tile {

    @Override
    public char getCharacter() {
        return 'B';
    }

    @Override
    public String gettype() {
        return "building";
    }

    @Override
    public void action() {

    }
}

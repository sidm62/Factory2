package org.example;

public class Forest implements Tile {

    @Override
    public char getCharacter() {
        return 'F';
    }

    @Override
    public String gettype() {
        return "forest";
    }

    @Override
    public void action() {

    }
}

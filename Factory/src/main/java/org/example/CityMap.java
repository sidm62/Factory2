package org.example;
import java.util.Random;

public class CityMap extends Map {
    private final Random random = new Random();

    public CityMap(int width, int height) {
        super(width, height);
        generateMap();
    }

    @Override
    protected Tile createTile() {

        int tileType = random.nextInt(3);
        switch (tileType) {
            case 0:
                return new Road();
            case 1:
                return new Forest();
            case 2:
                return new Building();
            default:
                throw new IllegalStateException("Unknown tile type");
        }
    }

}

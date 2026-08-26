package org.example;
import java.util.Random;

public class WildernessMap extends Map{

    private final Random random = new Random();

    public WildernessMap(int width, int height) {
        super(width, height);
        generateMap();
    }

    @Override
    protected Tile createTile() {
        int tileType = random.nextInt(3);
        switch (tileType) {
            case 0:
                return new Swamp();
            case 1:
                return new Water();
            case 2:
                return new Forest();
            default:
                throw new IllegalStateException("Unknown tile type");
        }
    }
}

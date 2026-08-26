package org.example;



public abstract class Map {
    private final int width;
    private final int height;
    private final Tile[][] tiles;

    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.tiles = new Tile[width][height];

    }

    void generateMap() {
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                tiles[x][y] = createTile();
            }
        }
    }
    protected abstract Tile createTile();

    public void displayMap() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                System.out.print(tiles[x][y].getCharacter());
            }
            System.out.println();
        }
    }


}

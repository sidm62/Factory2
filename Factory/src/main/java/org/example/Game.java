package org.example;

import java.util.Scanner;

public class Game {

    public static Map createMap() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose map type:");
        System.out.println("1. City");
        System.out.println("2. Wilderness");

        int choice = scanner.nextInt();

        if (choice == 1) {
            return new CityMap(10, 10);
        } else if (choice == 2) {
            return new WildernessMap(10, 10);
        } else {
            throw new IllegalArgumentException("Invalid map type");
        }
    }

public static void main(String[] args) {

    Map map = createMap();
    map.displayMap();
}
}


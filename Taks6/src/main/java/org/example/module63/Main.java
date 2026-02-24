package org.example.module63;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Place pet near center of 400x400 panel so it's visible
        Pet pet = new Pet(180, 180);
        PetController controller = new PetController(pet);
        Petview view = new Petview(pet, controller);


        JFrame frame = new JFrame("Virtual Pet Walker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(view);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

}

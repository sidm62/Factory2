package org.example.module63;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Petview extends JPanel implements MouseListener, MouseMotionListener {

    private Pet pet;
    private PetController controller;
    private Image petImage;
    private double mouseX;
    private double mouseY;
    private boolean mouseInside = false;
    private Timer timer;

    public Petview(Pet pet, PetController controller) {
        this.pet = pet;
        this.controller = controller;

        setPreferredSize(new Dimension(600, 400));

        setBackground(Color.LIGHT_GRAY);


        try {

            java.net.URL imageUrl = new java.net.URL(
                    "https://static.scientificamerican.com/sciam/cache/file/9CAE9C60-8BC5-4CA3-95C180EFACDD99FD_source.jpg?w=900"
            );
            petImage = new ImageIcon(imageUrl).getImage();
        } catch (Exception e) {
            e.printStackTrace();

            petImage = null;
        }

        addMouseListener(this);
        addMouseMotionListener(this);


        timer = new Timer(16, e -> update());
        timer.start();
    }

    private void update() {
        if (mouseInside && !pet.hasReached(mouseX, mouseY)) {
            controller.updatePetPosition(mouseX, mouseY);
        }
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (petImage != null) {
            g.drawImage(
                    petImage,
                    (int) pet.getX(),
                    (int) pet.getY(),
                    pet.getSize(),
                    pet.getSize(),
                    this
            );
        }
    }



    @Override
    public void mouseMoved(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
        mouseInside = true;
    }

    @Override
    public void mouseExited(MouseEvent e) {
        mouseInside = false;
    }


    @Override public void mouseDragged(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
}
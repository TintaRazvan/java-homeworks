package isp.lab10.raceapp;

import javax.swing.*;
import java.awt.*;

class CarPanel extends JPanel {
    private int[] carPositions;
    private String[] carNames;
    private Color[] carColors;
    private java.util.List<String> standings = new java.util.ArrayList<>();
    private java.util.Map<String, Long> raceTimes = new java.util.HashMap<>();


    public CarPanel() {
        carPositions = new int[4];
        carNames = new String[]{"Red car", "Blue car", "Green car", "Yellow car"};
        carColors = new Color[]{Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW};
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (int i = 0; i < 4; i++) {
            int yPos = 50 + i * 50; // Vertical position of the car
            int xPos = carPositions[i]; // Horizontal position of the car
            int carSize = 30; // Size of the car

            g.setColor(carColors[i]);
            g.fillOval(xPos, yPos, carSize, carSize);
            g.setColor(Color.BLACK);
            g.drawString(carNames[i], xPos, yPos - 5);
        }
        g.setColor(Color.BLACK);
        g.drawString("Standings", 10, 240);
        for(int i=0;i<standings.size();i++){
            String car=standings.get(i);
            long time=raceTimes.get(car);
            g.drawString((i + 1) + ". " + car + " - " + time + " ms", 10, 260 + i * 15);
        }
    }

    public void updateCarPosition(String carName, int distance) {
        int carIndex = getCarIndex(carName);
        if (carIndex != -1) {
            carPositions[carIndex] = distance;
            repaint();
        }
    }

    public void carFinished(String carName,long duration) {

        if(!standings.contains(carName)){
            standings.add(carName);
            raceTimes.put(carName,duration);
            System.out.println(carName + " finished in " + duration + " ms");
            repaint();
        }
    }

    private int getCarIndex(String carName) {
        for (int i = 0; i < 4; i++) {
            if (carNames[i].equals(carName)) {
                return i;
            }
        }
        return -1;
    }


}

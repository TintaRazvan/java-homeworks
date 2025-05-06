package isp.lab10.raceapp;
import java.awt.*;
import javax.swing.*;

public class CarRace {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Car Race");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CarPanel carPanel = new CarPanel();
        SemaphorePanel semaphorePanel = new SemaphorePanel();

      frame.add(semaphorePanel,BorderLayout.WEST);
      frame.add(carPanel,BorderLayout.CENTER);
      frame.setSize(600,300);
      frame.setVisible(true);

      SemaphoreThread semaphoreThread = new SemaphoreThread(semaphorePanel);
      semaphoreThread.start();

      try{
          semaphoreThread.join();
      }catch(InterruptedException e){
          e.printStackTrace();
      }
        RaceTimer raceTimer=new RaceTimer();
      raceTimer.start();

      PlaySound playSound = new PlaySound();
      playSound.playSound();

        Car car1 = new Car("Red car", carPanel);
        Car car2 = new Car("Blue car", carPanel);
        Car car3 = new Car("Green car", carPanel);
        Car car4 = new Car("Yellow car", carPanel);

        car1.start();
        car2.start();
        car3.start();
        car4.start();

        try{
            car1.join();
            car2.join();
            car3.join();
            car4.join();
        }catch(InterruptedException e){
            e.printStackTrace();
        }
        raceTimer.stopTimer();
        System.out.println("Total race duration: " + raceTimer.getTimeElapsed() + " ms");


        playSound.stopSound();
        System.out.println("All cars finished!");
    }


}


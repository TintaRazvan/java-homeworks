package edu.tucn.aut.isp.lab4.exercise1;

import java.time.LocalTime;

public class Exercise1 {

    public static void main(String[] args) {
        AquariumController controller=new AquariumController( "Aqua","Model Z", LocalTime.of(6,45));
        System.out.println(controller);
        controller.setCurrentTime(LocalTime.of(8,30));
        System.out.println(controller);
        //create an object
    }
}

package edu.tucn.aut.isp.lab4.exercise2;

public class Exercise2 {
    public static void main(String[] args) {

        FishFeeder feeder = new FishFeeder("AquaTech", "AutoFeeder X");


        System.out.println(feeder);


        feeder.dispense();
        feeder.dispense();


        System.out.println(feeder);


        feeder.refill();


        System.out.println(feeder);
    }
}

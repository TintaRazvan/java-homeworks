package edu.tucn.aut.isp.lab4.exercise2;

public class FishFeeder {
    private String manufacturer;
    private String model;
    public int meals;
    private static int meals_maxim=14;

    public void feed(){
        if(meals>0){
            meals--;
            System.out.println("Au mai ramas: " + meals + " mese");
        }else{
            System.out.println("Nu mai sunt mese");
        }

    }
    public void fillUp(){
        meals=meals_maxim;
        System.out.println("Rezervorul a fost resetat cu 14 mese");
    }

    @Override
    public String toString() {
        return "FishFeeder{" +
                "manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", meals=" + meals +
                '}';
    }
}

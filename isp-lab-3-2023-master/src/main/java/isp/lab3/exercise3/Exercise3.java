package isp.lab3.exercise3;

public class Exercise3 {
    public static void main(String[] args) {
        Vehicle car1=new Vehicle("Dacia","Logan",150,'B');
        Vehicle car2=new Vehicle("BMW","X5",270,'D');

        System.out.println(car1.toString());
        System.out.println(car2.toString());

        car1.setModel("Dacia");
        car1.getModel();
        car2.setModel("BMW");
        car2.getModel();

        System.out.println(car1.toString());
        System.out.println("car1 = car2? "+car1.equals(car2));
         Vehicle car3=new Vehicle("Dacia","Logan",150,'B');
         System.out.println("car1= car3? "+car1.equals(car3));
         System.out.println("Number of vehicles created: "+Vehicle.getVehicleCount());








    }
}

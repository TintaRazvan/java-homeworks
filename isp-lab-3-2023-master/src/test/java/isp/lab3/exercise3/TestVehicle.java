package isp.lab3.exercise3;

import org.junit.Assert;
import org.junit.Test;

public class TestVehicle {
    @Test
            public void testToString(){
        Vehicle vehicle=new Vehicle("BMW","X5",270,'D');
        Assert.assertEquals("Vehicle{model='BMW', type='X5', speed=270, fuelType=D}",vehicle.toString());
        vehicle.setSpeed(200);
        vehicle.setFuelType('B');
        Assert.assertEquals("Vehicle{model='BMW', type='X5', speed=200, fuelType=B}",vehicle.toString());
    }

}

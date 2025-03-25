package edu.tucn.aut.isp.lab4.exercise1;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;

class AquariumControllerTest {
    //implement minimal tests
    @Test
    void dummyTestNPE() {
        Assertions.assertThrows(
                NullPointerException.class, () -> {Integer nullInt = null; nullInt.toString();});
    }
    @Test
    void testSetCurrentTime() {
        AquariumController controller=new AquariumController("AquaTech","Model X", LocalTime.of(14,45));
        controller.setCurrentTime(LocalTime.of(14,45));
        Assertions.assertEquals("AquariumController{manufacturer='AquaTech', model='Model X', currentTime=14:45}",controller.toString());

    }
}

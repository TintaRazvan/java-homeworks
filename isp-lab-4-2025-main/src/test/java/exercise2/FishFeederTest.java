package exercise2;

import edu.tucn.aut.isp.lab4.exercise2.FishFeeder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FishFeederTest {
    @Test
    void testFillUp(){
        FishFeeder f = new FishFeeder();
        f.feed();
        f.fillUp();
        Assertions.assertEquals(14,f.meals);
    }
    @Test
    void testfeed(){
        FishFeeder f = new FishFeeder();
        f.fillUp();
        f.feed();
        Assertions.assertEquals(13,f.meals);
    }
}

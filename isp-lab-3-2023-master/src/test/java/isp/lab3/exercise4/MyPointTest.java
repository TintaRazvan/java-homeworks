package isp.lab3.exercise4;

import org.junit.Assert;
import org.junit.Test;

public class MyPointTest {
    @Test public void distance(){
    MyPoint myPoint = new MyPoint(  3,4,5);
    MyPoint myPoint2 = new MyPoint(  0,0,0);
    Assert.assertEquals(7.071,myPoint.distance(0,0,0), 0.0001);
    Assert.assertEquals(7.071,myPoint2.distance(myPoint), 0.0001);
    }

}

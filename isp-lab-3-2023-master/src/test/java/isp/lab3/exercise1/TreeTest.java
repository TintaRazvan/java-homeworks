package isp.lab3.exercise1;

import org.junit.Assert;
import org.junit.Test;

public class TreeTest {
    @Test
    public void testGrow(){
        Tree tree = new Tree();
        Assert.assertEquals(17,tree.grow(2));
        Assert.assertEquals(18,tree.grow(1));
        Assert.assertEquals(18,tree.grow(-1));


    }
    @Test
    public void testToString(){
        Tree tree = new Tree();
        Assert.assertEquals("Tree{height=15}",tree.toString());
        tree.grow(5);
        Assert.assertEquals("Tree{height=20}",tree.toString());
        tree.grow(-1);
        Assert.assertEquals("Tree{height=20}",tree.toString());
    }
}

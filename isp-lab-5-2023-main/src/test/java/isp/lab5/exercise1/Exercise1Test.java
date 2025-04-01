package isp.lab5.exercise1;

import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import static org.junit.Assert.*;

/**
 * @author Radu Miron
 * @version 1
 */
public class Exercise1Test {
    private static final Logger log = LoggerFactory.getLogger(Exercise1Test.class);

    @Test
    public void testOrderCreation(){
            Customer customer=new Customer("C001","Test Customer", "555-5555");
            Order order=new Order("O001",customer);
            assertEquals("O001",order.getOrderId());
            assertSame(customer,order.getCustomer());
            assertEquals(0,order.getProducts().size());
            assertEquals(0.0,order.getTotalPrice(),0.001);


    }
    @Test
    public void testAddProduct(){
        Customer customer=new Customer("C001","Test Customer", "555-5555");
        Order order=new Order("O001",customer);
        Product p1=new Product("P001", "Test Product", 10.0,ProductCategory.ELECTRONICS);
        order.addProduct(p1);
        assertEquals(1,order.getProducts().size());
        assertEquals(10.0,order.getTotalPrice(),0.001);

        Product p2=new Product("P002", "Another Product", 15.0,ProductCategory.TOYS);
        order.addProduct(p2);

        assertEquals(2,order.getProducts().size());
        assertEquals(25.0,order.getTotalPrice(),0.001);
    }
    @Test
    public void testRemoveProduct(){
        Customer customer=new Customer("C001","Test Customer", "555-5555");
        Order order=new Order("O001",customer);
        Product p1=new Product("P001", "Test Product", 10.0,ProductCategory.ELECTRONICS);
        Product p2=new Product("P002", "Another Product", 15.0,ProductCategory.TOYS);

        order.addProduct(p1);
        order.addProduct(p2);

        assertEquals(2,order.getProducts().size());
        assertEquals(25.0,order.getTotalPrice(),0.001);
        order.removeProduct(p1);
        assertEquals(1,order.getProducts().size());
        assertEquals(15.0,order.getTotalPrice(),0.001);
    }
}

package isp.lab3.exercise5;


import org.junit.Assert;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class VendingMachineTest {

    @Test
    public void testDisplayProducts() {
        VendingMachine vm = new VendingMachine();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        vm.displayProducts();

        String expectedOutput = "Available products:\n" +
                "1: Apple - 5 coins\n" +
                "2: Banana - 3 coins\n" +
                "3: Water - 2 coins\n" +
                "4: Soda - 7 coins\n" +
                "5: Chips - 10 coins";

        // Normalize line endings and trim spaces
        Assert.assertEquals("Available products:\n1: Apple - 5 coins\n2: Banana - 3 coins\n3: Water - 2 coins\n4: Soda - 7 coins\n5: Chips - 10 coins".replace("\r\n", "\n").trim(), output.toString().replace("\r\n", "\n").trim());

    }
    @Test
    public void testInsertCoin() {
        VendingMachine vm = new VendingMachine();

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));

        vm.insertCoin(10);

        String expectedOutput = "Inserted: 10. Current credit: 10";
        Assert.assertEquals(expectedOutput, output.toString().trim());
    }
    @Test
    public void testSelectProduct() {
        VendingMachine vm = new VendingMachine();
        vm.insertCoin(10);

        String result = vm.selectProduct(1);
        System.out.println("Result: [" + result + "]");
        Assert.assertEquals("Dispensing: Apple", result);

        result = vm.selectProduct(2);
        System.out.println("Result: [" + result + "]");
        Assert.assertEquals("Not enough money", result);

        result = vm.selectProduct(99);
        System.out.println("Result: [" + result + "]");
        Assert.assertEquals("Invalid product", result);
    }
}




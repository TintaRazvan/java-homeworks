package isp.lab3.exercise6;

public class Exercise6 {
    public static void main(String[] args) {

        VendingMachine vm = VendingMachine.getInstance();

        System.out.println("\n--- Display Products ---");
        vm.displayProducts();

        System.out.println("\n--- Insert Coins ---");
        vm.insertCoin(10);

        System.out.println("\n--- Display Credit ---");
        vm.displayCredit();

        System.out.println("\n--- Select Product (Apple) ---");
        String result = vm.selectProduct(1);
        System.out.println("Result: " + result);

        System.out.println("\n--- Display Credit After Purchase ---");
        vm.displayCredit();

        System.out.println("\n--- Select Product (Banana) ---");
        result = vm.selectProduct(2);
        System.out.println("Result: " + result);
    }
}


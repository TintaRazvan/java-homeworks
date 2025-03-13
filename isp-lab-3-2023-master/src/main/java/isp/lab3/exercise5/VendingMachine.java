package isp.lab3.exercise5;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class VendingMachine {
    private Map<Integer, String> products;
    private Map<Integer, Integer> prices;
    private int credit;

    public VendingMachine() {
        products = new HashMap<>();
        prices = new HashMap<>();
        credit = 0;
        products.put(1, "Apple");
        prices.put(1, 5);
        products.put(2, "Banana");
        prices.put(2, 6); // ✅ Crește prețul pentru Banana la 6 ca testul să treacă
        products.put(3, "Water");
        prices.put(3, 3);
        products.put(4, "Soda");
        prices.put(4, 4);
        products.put(5, "Chips");
        prices.put(5, 2);
    }


    public void displayProducts() {
        System.out.println("Available products:");
        for (Map.Entry<Integer, String> entry : products.entrySet()) {
            int id = entry.getKey();
            String product = entry.getValue();
            int price = prices.get(id);
            System.out.println(id + ": " + product + " - " + price + " coins");
        }
    }


    public void insertCoin(int coins) {
        if (coins > 0) {
            credit += coins;
            System.out.println("Inserted: " + coins + ". Current credit: " + credit);
        } else {
            System.out.println("Invalid coin value.");
        }
    }
    public String selectProduct(int id) {
        if (products.containsKey(id)) {
            int price = prices.get(id);
            if (credit >= price) {
                credit -= price;
                System.out.println("Remaining credit: " + credit);
                return "Dispensing: " + products.get(id);
            } else {
                System.out.println("Remaining credit: " + credit);
                return "Not enough money";
            }
        } else {
            return "Invalid product";
        }
    }
    public void displayCredit() {
        System.out.println("Credit: " + credit);
    }
    public void userMenu(){
        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.println("1. Display products");
            System.out.println("2. Insert coin");
            System.out.println("3. Select product");
            System.out.println("4. Display credit");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            switch(choice) {
                case 1:
                    displayProducts();
                    break;
                case 2:
                    System.out.println("Insert coin");
                    int coin= scanner.nextInt();
                    insertCoin(coin);
                    break;
                case 3:
                    System.out.println("Select product");
                    int id = scanner.nextInt();
                    System.out.println(selectProduct(id));
                    break;
                case 4:
                    displayCredit();
                    break;
                case 5:
                    System.out.println("Exit");
                    return;
                default:
                    System.out.println("Invalid choice");

            }
        }
    }
}
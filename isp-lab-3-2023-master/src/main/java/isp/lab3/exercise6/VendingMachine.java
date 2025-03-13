package isp.lab3.exercise6;

import java.util.HashMap;
import java.util.Map;

public class VendingMachine {
    private static VendingMachine instance;
    private Map<Integer,String> products;
    private Map<Integer,Integer> prices;
    private int credit;

    private VendingMachine() {
        products = new HashMap<Integer,String>();
        prices=new HashMap<>();
        credit=0;

        products.put(1, "Apple");
        prices.put(1, 5);
        products.put(2, "Banana");
        prices.put(2, 6);
        products.put(3, "Water");
        prices.put(3, 3);
        products.put(4, "Soda");
        prices.put(4, 4);
        products.put(5, "Chips");
        prices.put(5, 2);

    }
    public static VendingMachine getInstance() {
        if (instance == null) {
            instance = new VendingMachine();
        }
        return instance;
    }
    public void displayProducts() {
        for (Map.Entry<Integer, String> entry : products.entrySet()) {
            int id=entry.getKey();
            String product=entry.getValue();
            int price=prices.get(id);
            System.out.println(id+" "+product+" "+price);
        }
    }
    public void insertCoin(int coins){

        credit+=coins;
        System.out.println(credit);
    }
    public String selectProduct(int id) {
        if(products.containsKey(id)){
            int price=prices.get(id);
            if(credit>=price){
                credit-=price;
                return "Dispensing: " + products.get(id);
            }else{
                return "Not enough money";
            }
        }else{
            return "Invalid product";
        }
    }
    public void displayCredit() {
        System.out.println(credit);
    }
}

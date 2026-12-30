/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Map;
import java.util.HashMap;

/**
 *
 * @author jjt
 */
public class ShoppingCart {

    private Map<String, Item> cart;

    public ShoppingCart() {
        this.cart = new HashMap<>();
    }

    public void add(String product, int price) {
        if (cart.keySet().contains(product)) {
            increaseQuantity(product);
        } else {
            cart.put(product, new Item(product, 1, price));
        }
    }

    public int price() {
        int sum = 0;
        for (Item item : cart.values()) {
            sum += item.price();
        }
        return sum;
    }

    public void print() {
        for (String key : cart.keySet()) {
            System.out.println(key + ": " + cart.get(key).getQty());
        }
    }

    public void increaseQuantity(String product) {
        cart.get(product).increaseQuantity();
    }

   

}

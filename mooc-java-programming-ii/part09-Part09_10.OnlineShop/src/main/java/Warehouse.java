/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Map;
import java.util.HashMap;
import java.util.Set;

/**
 *
 * @author jjt
 */
public class Warehouse {

    private Map<String, Integer> hashmap;
    private Map<String, Integer> stockHashmap;

    public Warehouse() {
        this.hashmap = new HashMap<>();
        this.stockHashmap = new HashMap<>();
    }

    public void addProduct(String product, int price, int stock) {
        hashmap.put(product, price);
        stockHashmap.put(product, stock);
    }

    public int price(String product) {
        if (hashmap.containsKey(product)) {
            return hashmap.get(product);
        }
        return -99;
    }

    public int stock(String product) {
        if (stockHashmap.containsKey(product)) {
            return stockHashmap.get(product);
        }
        return 0;
    }

    public boolean take(String product) {
        if (stockHashmap.containsKey(product) && stockHashmap.get(product) > 0) {
            int remainingStock = stockHashmap.get(product);
            remainingStock -= 1;
            stockHashmap.put(product, remainingStock);
            return true;
        }
        return false;

    }

    public Set<String> products() {
        return hashmap.keySet();
    }
}

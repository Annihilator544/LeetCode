/*
 * @lc app=leetcode id=1357 lang=java
 *
 * [1357] Apply Discount Every n Orders
 */

// @lc code=start

import java.util.HashMap;
import java.util.Map;

class Cashier {
    private int n;
    private int discount;
    private int count = 0;
    private Map<Integer,Integer> products;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            this.products.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += (double)this.products.get(product[i]) * (double)amount[i];
        }
        if(count % n == 0){
            bill *= (100 - discount);
            bill /= 100;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
// @lc code=end


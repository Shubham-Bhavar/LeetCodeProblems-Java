
/*
 * LeetCode 1357: Apply Discount Every n Orders
 *
 * Approach: HashMap + Simulation
 *
 * 1. Store product prices in a HashMap.
 * 2. Calculate the customer's total bill.
 * 3. Increase the customer counter.
 * 4. Apply discount to every nth customer.
 *
 * Time Complexity: O(p + m)
 * Space Complexity: O(p)
 */

import java.util.*;

class Cashier {

    HashMap<Integer, Integer> prices = new HashMap<>();
    int n, discount, count = 0;

    public Cashier(int n, int discount,
                   int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            this.prices.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;
        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += this.prices.get(product[i]) * amount[i];
        }

        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}

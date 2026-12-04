package TacoShop;

import java.util.ArrayList;


public class Order {

    private ArrayList<MenuItem> items;

    public Order() {
        items = new ArrayList<>();
    }
    public void addItem(MenuItem item) {
        items.add(item);
    }
    public ArrayList<MenuItem> getItems() {
        return items;
    }
    public boolean isEmpty() {
        return items.isEmpty();
    }
    public void clearOrder() {
        items.clear();
    }
    public double getTotal() {

        double total = 0;

        for (MenuItem item : items) {
            total += item.calculatePrice();
        }

        return total;
    }
}

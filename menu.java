/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package restrant;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class menu extends Model implements GenerlOps<MenuItem> {

    private static int baseCounter;
    private ArrayList<MenuItem> items;

    public menu(ArrayList<MenuItem> items) {
        super(++baseCounter);
        this.items = items;
    }

    public menu() {
        super(++baseCounter);
        this.items = new ArrayList<>();
    }

    @Override
    public void add(MenuItem items) {
        this.items.add(items);
    }

    public ArrayList<MenuItem> getItems() {
        return items;
    }

    public void setItems(ArrayList<MenuItem> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        String result = "";
        for (MenuItem item : items) {
            result += item.toString();
        }
        return result;
    }

}

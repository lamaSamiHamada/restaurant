/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package restrant;

/**
 *
 * @author HP
 */
public class MenuItem extends Model {

    private static int baseCounter;
    private String item;
    private String description;
    private double price;

    public MenuItem(String item, String description, double price) {
        super(++baseCounter);
        this.item = item;
        this.description = description;
        this.price = price;
    }

    public MenuItem(String item, double price) {
        super(++baseCounter);
        this.item = item;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "#" + getId() + " " + getItem() + " " + getPrice();
    }

}

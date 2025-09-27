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
public class GruopMI extends MenuItem {

    private int numberOfPeople;

    public GruopMI(int numberOfPeople, String item, String description, double price) {
        super(item, description, price);
        this.numberOfPeople = numberOfPeople;
    }

    public GruopMI(int numberOfPeople, String item, double price) {
        super(item, price);
        this.numberOfPeople = numberOfPeople;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(int numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

    @Override
    public String toString() {
        return super.toString() + " " + getNumberOfPeople();
    }

}

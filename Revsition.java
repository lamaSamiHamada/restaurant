package restrant;

import java.util.Date;
import javafx.scene.chart.PieChart.Data;

public class Revsition extends Model {

    private Table table;
    private Customer customer;
    private int numberOfPeople;
    private Data data;
    private static int baseCounter;

    public Revsition(Table table, Customer customer, int numberOfPeople) {
        super(++baseCounter);
        this.table = table;
        this.customer = customer;
        this.numberOfPeople = numberOfPeople;

    }

    Revsition(Table t, Customer c, int numOfPeople, Data data) {
        super(++baseCounter);
        this.table = table;
        this.customer = customer;
        this.numberOfPeople = numberOfPeople;
        this.data = data;
    }

    public Data getData() {
        return data;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public Table getTable() {
        return table;
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    public void setNumberOfPeople(int numberOfPeople) {
        this.numberOfPeople = numberOfPeople;
    }

}

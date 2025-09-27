/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package restrant;

import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author HP
 */
public class Retaurant {

    String name;
    String mobileNumber;
    ArrayList<Table> table;
    ArrayList<Customer> customer;
    ArrayList<Waiter> waiter;
    ArrayList<Revsition> revsition;
    ArrayList<Bill> bill;
    ArrayList<Order> order;
    menu me;
    //هذا الخطوة عشان اخلي بس في مشروعي نسخة واحدة من  كلاس
    private static Retaurant instance;

    public static Retaurant getInstasce() {
        if (instance == null) {
            instance = new Retaurant();
        }
        return instance;

    }

    Retaurant() {
        table = new ArrayList<>();
        customer = new ArrayList<>();
        waiter = new ArrayList<>();
        revsition = new ArrayList<>();
        bill = new ArrayList<>();
        order = new ArrayList<>();
        me = new menu();
        fillData();
    }

    public void fillData() {
        me.add(new MenuItem("shawrma", 19));
        me.add(new MenuItem("ice cream", 9));
        me.add(new GruopMI(4, "Rice", 40));
    }

    public menu getMe() {
        return me;
    }

    public void setMe(menu me) {
        this.me = me;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public ArrayList<Table> getTable() {
        return table;
    }

    public void setTable(ArrayList<Table> table) {
        this.table = table;
    }

    public ArrayList<Customer> getCustomer() {
        return customer;
    }

    public void setCustomer(ArrayList<Customer> customer) {
        this.customer = customer;
    }

    public ArrayList<Waiter> getWaiter() {
        return waiter;
    }

    public void setWaiter(ArrayList<Waiter> waiter) {
        this.waiter = waiter;
    }

    public ArrayList<Revsition> getRevsition() {
        return revsition;
    }

    public void setRevsition(ArrayList<Revsition> revsition) {
        this.revsition = revsition;
    }

    public ArrayList<Bill> getBill() {
        return bill;
    }

    public void setBill(ArrayList<Bill> bill) {
        this.bill = bill;
    }

    public ArrayList<Order> getOrder() {
        return order;
    }

    public void setOrder(ArrayList<Order> order) {
        this.order = order;
    }

    public void addTable(Table table) {
        this.table.add(table);
    }

    public void editTable(int tableId, int newCapacity) {
        for (Table t : table) {
            if (t.getId() == tableId) {
                t.setMaxCapacity(newCapacity);
            }
        }
    }

    public void removeTable(int tableId) {
        Table t = getTableById(tableId);
        table.remove(t);
    }

    public Table getTableById(int tableId) {
        for (Table t : table) {
            if (t.getId() == tableId) {
                return t;
            }
        }
        return null;
    }

    public void addResvsition(int tableId, int customerId, int numOfPeople, Date date) {
        Table t = getTableById(tableId);
        Customer c = getCustomerId(customerId);
        this.revsition.add(new Revsition(t, c, numOfPeople));
    }

    public Customer getCustomerId(int customerId) {
        for (Customer c : customer) {
            if (c.getId() == customerId) {
                return c;
            }
        }
        return null;
    }

    public MenuItem getOrderId(int orderItemId) {
        for (MenuItem i : me.getItems()) {
            if (i.getId() == orderItemId) {
                return i;
            }
        }
        return null;
    }

    public void addOrder(Order order) {
        this.order.add(order);
    }

    public Order getOrderOFTable(int tableId) {
        for (Order o : order) {
            if (o.getTable().getId() == tableId) {
                return o;
            }
        }
        return null;

    }

    public void addCustomer(Customer customer) {
        this.customer.add(customer);
    }

    public void addWaiter(Waiter waiter) {
        this.waiter.add(waiter);
    }
}

package restrant;

import java.util.ArrayList;
import java.util.Date;

public class Order extends Model implements GenerlOps<OrderItem> {

    private static int baseCounter;
    private ArrayList<OrderItem> list;
    private int status;
    private Table table;
    private Customer customer;
    private Waiter waiter;
    private Date date;

    public Order(ArrayList<OrderItem> list, int status, Table table, Customer customer, Waiter waiter, Date date) {
        super(++baseCounter);
        this.list = list;
        this.status = status;
        this.table = table;
        this.customer = customer;
        this.waiter = waiter;
        this.date = date;
    }

    public Order(Table table) {
        super(++baseCounter);
        this.list = new ArrayList<>();
        this.status = NewClass.ORDER_JUST_ORDERD;
        this.table = table;
        this.date = new Date();
    }

    @Override
    public void add(OrderItem item) {
        list.add(item);
    }

    public ArrayList<OrderItem> getList() {
        return list;
    }

    public void setList(ArrayList<OrderItem> list) {
        this.list = list;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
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

    public Waiter getWaiter() {
        return waiter;
    }

    public void setWaiter(Waiter waiter) {
        this.waiter = waiter;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        String orderItme = "";
        for (OrderItem oi : list) {
            orderItme += oi.getMenuitem().getItem() + " " + oi.getMenuitem().getPrice() + " " + oi.getQuantiy();
        }
        return table.getId() + NewClass.getOrderStatusString(status) + orderItme;
    }

}

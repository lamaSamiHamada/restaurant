package restrant;

import java.util.Date;

public class Bill extends Model {

    private static int baseCounter;
    Table table;
    Order order;
    double discount;
    double tips;
    Date date;

    public Bill(Table table, Order order, double discount, double tips, Date date) {
        super(++baseCounter);
        this.table = table;
        this.order = order;
        this.discount = discount;
        this.tips = tips;
        this.date = date;
    }

    public Bill(Table table, Order order, double discount, Date date) {
        super(++baseCounter);
        this.table = table;
        this.order = order;
        this.discount = discount;

        this.date = date;
    }

    public Bill(Table table, Order order, Date date) {
        super(++baseCounter);
        this.table = table;
        this.order = order;
        this.date = date;
    }
}

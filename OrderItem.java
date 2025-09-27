package restrant;

public class OrderItem extends Model {

    private static int baseCounter;
    private MenuItem menuitem;
    private int quantiy;

    public OrderItem(MenuItem menuitem, int quantiy) {
        super(++baseCounter);
        this.menuitem = menuitem;
        this.quantiy = quantiy;
    }

    public int getQuantiy() {
        return quantiy;
    }

    public void setQuantiy(int quantiy) {
        this.quantiy = quantiy;
    }

    public MenuItem getMenuitem() {
        return menuitem;
    }

    public void setMenuitem(MenuItem menuitem) {
        this.menuitem = menuitem;
    }

}

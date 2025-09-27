package restrant;

public class Table extends Model {

    private static int baseCounter;
    private boolean state;
    private int maxCapacity;

    public Table(boolean state, int maxCapacity) {
        super(++baseCounter);
        this.state = state;
        this.maxCapacity = maxCapacity;
    }

    public Table(int maxCapacity) {
        super(++baseCounter);
        this.maxCapacity = maxCapacity;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    public boolean getState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    @Override
    public String toString() {
        String strState = "Reseved";
        if (!state) {
            strState = "Available";
        }
        return "#" + getId() + "/ M.Cap: " + getMaxCapacity() + " status: " + strState;
    }

}

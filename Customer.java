package restrant;

public class Customer extends person {

    private int mobileNumbr;
    private static int baseCounter;

    public Customer(int mobileNumbr, String name) {
        super(name, ++baseCounter);
        this.mobileNumbr = mobileNumbr;
    }

    public int getMobileNumbr() {
        return mobileNumbr;
    }

    public void setMobileNumbr(int mobileNumbr) {
        this.mobileNumbr = mobileNumbr;
    }

    @Override
    public String toString() {
        return "# " + getId() + " Name: " + getName() + " mobileNumbr: " + getMobileNumbr();
    }

}

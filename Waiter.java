package restrant;

public class Waiter extends person {

    private int salary;
    private static int baseCounter;

    public Waiter(String name, int salary) {
        super(name, ++baseCounter);
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "# " + getId() + " Name: " + getName() + " Salary: " + getSalary();
    }
}

package restrant;

import java.util.Date;
import java.util.Scanner;

public class NewMain {

    static Scanner scanner;
    static Retaurant rasturant;

    public static void main(String[] args) {
        rasturant = new Retaurant();
        scanner = new Scanner(System.in);

        int choice;
        do {
            System.out.println("1-Display table list");
            System.out.println("2-Add waiter");
            System.out.println("3-Add customer");
            System.out.println("4- Exit");

            System.out.println("Enter your choice:");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    displayTableList();

                    break;
                case 2:
                    addWaiter();
                    break;
                case 3:
                    addCustomer();
                    break;
            }
        } while (choice != 4);

    }
    int capecity;

    private static void displayTableList() {

        int choice;
        do {
            for (Table t : rasturant.getTable()) {
                System.out.println(t);
            }
            System.out.println("1-Add new Table");
            System.out.println("2-Remove table");
            System.out.println("3-Edit table ");
            System.out.println("4-Book a table ");
            System.out.println("5-Display table order ");
            System.out.println("6- Order");
            System.out.println("7- Retarn to main menu");
            System.out.println("Enter your choice:");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Capecity: ");
                    int capecity = scanner.nextInt();
                    rasturant.addTable(new Table(capecity));
                    break;
                case 2:
                    System.out.println("Table id:");
                    int tablId = scanner.nextInt();
                    rasturant.removeTable(tablId);
                    break;
                case 3:
                    System.out.println("Table id:");
                    int tableId = scanner.nextInt();
                    System.out.println("Capacity:");
                    int capcity = scanner.nextInt();
                    rasturant.editTable(tableId, capcity);
                    break;
                case 4:
                    System.out.println("Please enter table id :");
                    int table_id = scanner.nextInt();
                    System.out.println("# of people");
                    int numOfPeople = scanner.nextInt();
                    System.out.println("Customer id: ");
                    int cusId = scanner.nextInt();
                    rasturant.addResvsition(table_id, cusId, numOfPeople, new Date());

                    break;
                case 5:
                    System.out.print("Table id; ");
                    int tabl_Id = scanner.nextInt();
                    Order o = rasturant.getOrderOFTable(tabl_Id);
                    System.out.println(o.toString());
                    break;

                case 6:
                    System.out.println("Please enter table id :");
                    int tableid = scanner.nextInt();
                    int itemNum;
                    int quantity;
                    System.out.println(rasturant.getMe());
                    Order order = new Order(rasturant.getTableById(tableid));
                    do {
                        System.out.println("Enter itemNum");
                        itemNum = scanner.nextInt();
                        System.out.println("Enter item quantity");
                        quantity = scanner.nextInt();
                        order.add(new OrderItem(rasturant.getOrderId(itemNum), quantity));
                        System.out.println("Enter -1 to stop");
                    } while (itemNum != -1);
                    rasturant.addOrder(order);
                    break;
            }
        } while (choice != 7);

    }

    private static void addWaiter() {
        int salary = 0;
        int number = 0;
        while (number != 2) {
            for (Waiter w : rasturant.getWaiter()) {
                System.out.println(w);
            }
            System.out.println("1-Add new waiter: ");
            System.out.println("2-Exist");

            System.out.println("Enter your number");
            number = scanner.nextInt();
            switch (number) {
                case 1:
                    System.out.println("salary: ");
                    salary = scanner.nextInt();
                    System.out.println("Name: ");
                    String name = scanner.next();
                    rasturant.addWaiter(new Waiter(name, salary));

            }
        }
    }

    private static void addCustomer() {

        int mobileNum = 0;
        int number = 0;
        while (number != 2) {
            for (Customer c : rasturant.getCustomer()) {
                System.out.println(c);
            }
            System.out.println("1-Add new castomer: ");
            System.out.println("2-Exist");

            System.out.println("Enter your number");
            number = scanner.nextInt();
            switch (number) {
                case 1:
                    System.out.println("mobile Number: ");
                    mobileNum = scanner.nextInt();
                    System.out.println("Name: ");
                    String name = scanner.next();
                    rasturant.addCustomer(new Customer(mobileNum, name));

                    break;

            }
        }
    }
}

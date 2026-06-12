import java.util.Scanner;

/**
 * Step 1: Defining Consumer Class
 * This class stores data related to the consumer.
 * Uses Encapsulation by making fields private.
 */
class Consumer {
    private int id;
    private String name;
    private int unitsConsumed;

    // Constructor to initialize attributes
    public Consumer(int id, String name, int unitsConsumed) {
        this.id = id;
        this.name = name;
        this.unitsConsumed = unitsConsumed;
    }

    // Getters to access private fields
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }
}

/**
 * Step 2: Defining  TariffCalculator Class
 * This class handles the business logic for billing.
 */
class TariffCalculator {

    /**
     * Step 3 & 4: Method to calculate bill based on slab logic
     * Slab Rates:
     * 0-100   : ₹1.5
     * 101-200 : ₹2.5
     * 201-300 : ₹4.0
     * Above 300: ₹6.0
     */
    public double generateBill(Consumer consumer) {
        int units = consumer.getUnitsConsumed();
        double billAmount = 0;

        if (units <= 100) {
            billAmount = units * 1.5;
        } else if (units <= 200) {
            billAmount = (100 * 1.5) + (units - 100) * 2.5;
        } else if (units <= 300) {
            billAmount = (100 * 1.5) + (100 * 2.5) + (units - 200) * 4.0;
        } else {
            billAmount = (100 * 1.5) + (100 * 2.5) + (100 * 4.0) + (units - 300) * 6.0;
        }

        // Step 5: Adding optional Fixed Charges (e.g., ₹50)
        double fixedCharges = 50.0;
        return billAmount + fixedCharges;
    }

    /**
     * Step 7: Display Bill Details
     */
    public void displayBill(Consumer consumer) {
        double totalBill = generateBill(consumer);
        System.out.println("\n--- Electricity Bill ---");
        System.out.println("Consumer ID   : " + consumer.getId());
        System.out.println("Name          : " + consumer.getName());
        System.out.println("Units Consumed: " + consumer.getUnitsConsumed());
        System.out.println("------------------------");
        System.out.println("Total Amount  : ₹" + totalBill);
        System.out.println("------------------------");
    }
}

/**
 * Step 8: Test in Main Method
 */
public class ElectricityBillSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Consumer Details:");
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Units Consumed: ");
        int units = scanner.nextInt();

        // Creating Consumer Object
        Consumer myConsumer = new Consumer(id, name, units);

        // Creating Calculator Object
        TariffCalculator calculator = new TariffCalculator();

        // Generating and displaying the bill
        calculator.displayBill(myConsumer);

        scanner.close();
    }
}

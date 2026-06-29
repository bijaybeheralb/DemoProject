import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();

        double billAmount = 0;

        // Step-by-step slab calculation
        if (units <= 100) {
            billAmount = units * 4.0;
        } else if (units <= 300) {
            billAmount = (100 * 4.0) + ((units - 100) * 6.0);
        } else {
            billAmount = (100 * 4.0) + (200 * 6.0) + ((units - 300) * 8.0);
        }

        // Adding 10% surcharge
        double surcharge = billAmount * 0.10;
        double totalBill = billAmount + surcharge;

        System.out.println("Base Bill: ₹" + billAmount);
        System.out.println("Surcharge (10%): ₹" + surcharge);
        System.out.println("Total Amount to Pay: ₹" + totalBill);
        sc.close();
    }
}

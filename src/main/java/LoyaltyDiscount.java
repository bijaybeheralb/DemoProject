import java.util.Scanner;

public class LoyaltyDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bill Amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter Membership (Platinum/Gold/Silver/None): ");
        String membership = sc.next().toUpperCase();

        double discount = 0;

        switch (membership) {
            case "PLATINUM": discount = 0.20; break;
            case "GOLD":     discount = 0.15; break;
            case "SILVER":   discount = 0.10; break;
            default:
                if (amount > 5000) {
                    discount = 0.05;
                }
        }

        double finalBill = amount - (amount * discount);
        System.out.println("Discount Applied: " + (discount * 100) + "%");
        System.out.println("Final Payable Amount: ₹" + finalBill);

        sc.close();
    }
}

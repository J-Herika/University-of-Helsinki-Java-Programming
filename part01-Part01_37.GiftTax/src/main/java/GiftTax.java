import java.util.Scanner;

public class GiftTax {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Value of the gift?");
        double giftValue = Double.parseDouble(scan.nextLine());

        double tax;

        if (giftValue >= 1_000_000) {
            tax = (142_100 + (giftValue - 1_000_000) * 0.17);
        } else if (giftValue >= 200_000) {
            tax = (22_100 + (giftValue - 200_000) * 0.15);
        } else if (giftValue >= 55_000) {
            tax = (4_700 + (giftValue - 55_000) * 0.12);
        } else if (giftValue >= 25_000) {
            tax = (1_700 + (giftValue - 25_000) * 0.1);
        } else if (giftValue >= 5_000) {
            tax = (100 + (giftValue - 5_000) * 0.08);
        } else {
            tax = 0;
        }

        if (tax == 0) {
            System.out.println("No tax!");
        } else {
            System.out.println("Tax: " + tax);
        }
    }
}

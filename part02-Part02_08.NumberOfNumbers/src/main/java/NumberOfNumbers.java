import java.util.Scanner;

public class NumberOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int totalInputted = 0;

        while (true) {

            System.out.println("Give a number:");
            int num = Integer.parseInt(scanner.nextLine());

            if (num == 0) {
                break;
            }
            totalInputted++;
        }

        System.out.println("Number of numbers: " + totalInputted);

    }
}

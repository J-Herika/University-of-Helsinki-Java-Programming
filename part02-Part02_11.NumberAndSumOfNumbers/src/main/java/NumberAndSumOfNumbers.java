import java.util.Scanner;

public class NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sumOfInputted = 0;
        int totalInputted = 0;

        while (true) {
            System.out.println("Give a number:");
            int num = Integer.parseInt(scanner.nextLine());

            if (num == 0) {
                break;
            }
            sumOfInputted += num;
            totalInputted++;
        }

        System.out.println("Sum of the numbers: " + sumOfInputted);
        System.out.println("Number of numbers: " + totalInputted);


    }
}

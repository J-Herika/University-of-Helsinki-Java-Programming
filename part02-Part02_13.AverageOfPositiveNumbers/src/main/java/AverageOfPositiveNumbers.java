import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sumOfInputted = 0;
        int totalInputted = 0;

        while (true) {
            System.out.println("Give a number:");
            int num = Integer.parseInt(scanner.nextLine());

            if (num >= 0) {
                if (num == 0) {
                    break;
                }
                totalInputted++;
                sumOfInputted += num;

            }

        }

        double average = sumOfInputted / (double) totalInputted;

        if (totalInputted >= 1 && sumOfInputted != 0) {
            System.out.println("Average of the numbers: " + average);
        } else {
            System.out.println("Cannot calculate the average");
        }

    }
}

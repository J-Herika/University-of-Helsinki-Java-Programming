import java.util.Scanner;

public class AverageOfNumbers {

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

        double average = sumOfInputted / (double) totalInputted;

        System.out.println("Average of the numbers: " + average);
    }
}

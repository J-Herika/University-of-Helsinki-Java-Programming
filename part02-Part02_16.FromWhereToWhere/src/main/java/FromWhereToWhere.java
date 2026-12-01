import java.util.Scanner;

public class FromWhereToWhere {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here

        System.out.println("Where to? ");
        int num = Integer.parseInt(scanner.nextLine());

        System.out.println("Where from?");
        int startingNum = Integer.parseInt(scanner.nextLine());

        for (int i = startingNum; i <= num; i++) {
            System.out.println(i);
        }
    }
}

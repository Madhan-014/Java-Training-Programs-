import java.util.Scanner;

public class NeonNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        if (number < 0) {
            System.out.println("Neon number is defined for non-negative integers");
            return;
        }

        long square = (long) number * number;
        long sum = 0;

        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }

        if (sum == number) {
            System.out.println("Neon number");
        } else {
            System.out.println("Not a neon number");
        }
    }
}

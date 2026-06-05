import java.util.Scanner;

public class SpyNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = Math.abs((long) scanner.nextInt());

        long sum = 0;
        long product = 1;

        while (number > 0) {
            long digit = number % 10;
            sum += digit;
            product *= digit;
            number /= 10;
        }

        if (sum == product) {
            System.out.println("Spy number");
        } else {
            System.out.println("Not a spy number");
        }
    }
}

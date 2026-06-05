import java.util.Scanner;

public class StrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        long value = Math.abs((long) number);
        int sum = 0;
        long temp = value;

        while (temp > 0) {
            int digit = (int) (temp % 10);
            sum += factorial(digit);
            temp /= 10;
        }

        if (value == sum) {
            System.out.println("Strong number");
        } else {
            System.out.println("Not a strong number");
        }
    }

    private static int factorial(int number) {
        int result = 1;
        for (int i = 2; i <= number; i++) {
            result *= i;
        }
        return result;
    }
}

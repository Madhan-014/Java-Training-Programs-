import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers");
            return;
        }

        long result = 1;
        for (int i = 2; i <= number; i++) {
            result *= i;
        }

        System.out.println("Factorial: " + result);
    }
}

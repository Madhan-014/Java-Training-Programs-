import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (number <= 1) {
            System.out.println("Not prime");
            return;
        }

        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                System.out.println("Not prime");
                return;
            }
        }

        System.out.println("Prime");
    }
}

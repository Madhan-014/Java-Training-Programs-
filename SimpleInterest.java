import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = scanner.nextDouble();
        System.out.print("Enter annual interest rate: ");
        double rate = scanner.nextDouble();
        System.out.print("Enter time in years: ");
        double years = scanner.nextDouble();

        double interest = (principal * rate * years) / 100;
        System.out.printf("Simple interest: %.2f%n", interest);
    }
}

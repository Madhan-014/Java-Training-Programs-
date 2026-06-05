import java.util.Scanner;

public class LCMCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int first = scanner.nextInt();
        System.out.print("Enter second number: ");
        int second = scanner.nextInt();

        int a = Math.abs(first);
        int b = Math.abs(second);

        if (a == 0 || b == 0) {
            System.out.println("LCM: 0");
            return;
        }

        int gcd = findGcd(a, b);
        long lcm = (long) a * b / gcd;
        System.out.println("LCM: " + lcm);
    }

    private static int findGcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
}

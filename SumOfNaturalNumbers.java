import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter N: ");
        int limit = scanner.nextInt();

        if (limit < 1) {
            System.out.println("Sum: 0");
            return;
        }

        long sum = (long) limit * (limit + 1) / 2;
        System.out.println("Sum: " + sum);
    }
}

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        long original = Math.abs((long) number);
        long reversed = 0;

        while (original > 0) {
            reversed = (reversed * 10) + (original % 10);
            original /= 10;
        }

        if (number < 0) {
            reversed *= -1;
        }

        System.out.println("Reversed number: " + reversed);
    }
}

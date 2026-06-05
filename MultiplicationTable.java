import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = scanner.nextInt();
        System.out.print("Enter range: ");
        int range = scanner.nextInt();
        if (range <= 0) {
            System.out.println("Range should be positive");
            return;
        }

        for (int i = 1; i <= range; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }
}

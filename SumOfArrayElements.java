import java.util.Scanner;

public class SumOfArrayElements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("Invalid array size");
            return;
        }

        int sum = 0;

        for (int i = 0; i < size; i++) {
            sum += scanner.nextInt();
        }

        System.out.println("Sum: " + sum);
    }
}

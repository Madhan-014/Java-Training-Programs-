import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveDuplicatesFromArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();
        if (size <= 0) {
            System.out.println("Invalid array size");
            return;
        }

        Set<Integer> uniqueValues = new LinkedHashSet<>();
        for (int i = 0; i < size; i++) {
            uniqueValues.add(scanner.nextInt());
        }

        for (int value : uniqueValues) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}

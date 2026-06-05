import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class LeaderElementsInArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();

        if (size <= 0) {
            System.out.println("No leaders in an empty array");
            return;
        }

        int[] numbers = new int[size];
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        List<Integer> leaders = new ArrayList<>();
        int maxFromRight = numbers[size - 1];
        leaders.add(maxFromRight);

        for (int i = size - 2; i >= 0; i--) {
            if (numbers[i] > maxFromRight) {
                maxFromRight = numbers[i];
                leaders.add(maxFromRight);
            }
        }

        Collections.reverse(leaders);
        for (int leader : leaders) {
            System.out.print(leader + " ");
        }
        System.out.println();
    }
}

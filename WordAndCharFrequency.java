import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class WordAndCharFrequency {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String[] words = text.trim().isEmpty() ? new String[0] : text.trim().split("\s+");
        System.out.println("Word count: " + words.length);

        Map<Character, Integer> frequency = new LinkedHashMap<>();
        for (char ch : text.toCharArray()) {
            if (!Character.isWhitespace(ch)) {
                frequency.put(ch, frequency.getOrDefault(ch, 0) + 1);
            }
        }

        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

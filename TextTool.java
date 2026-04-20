import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {
        String text = getInput();

        displayResults(text);
    }

    // Method to take input
    public static String getInput() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();
        sc.close();
        return input;
    }

    // Method to display all results
    public static void displayResults(String text) {
        System.out.println("Characters: " + countCharacters(text));
        System.out.println("Words: " + countWords(text));
        System.out.println("Vowels: " + countVowels(text));
    }

    // Count total characters
    public static int countCharacters(String text) {
        return text.length();
    }

    // Count total words
    public static int countWords(String text) {
        text = text.trim();

        if (text.isEmpty()) {
            return 0;
        }

        return text.split("\\s+").length;
    }

    // Count vowels
    public static int countVowels(String text) {
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
                count++;
            }
        }

        return count;
    }
}
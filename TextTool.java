import java.util.Scanner;

// Class that represents text analysis
class TextAnalyzer {
    private String text;

    // Constructor
    public TextAnalyzer(String text) {
        this.text = text;
    }

    // Method to count characters
    public int countCharacters() {
        return text.length();
    }

    // Method to count words
    public int countWords() {
        String trimmed = text.trim();

        if (trimmed.isEmpty()) {
            return 0;
        }jgjgj

        return trimmed.split("\\s+").length;
    }

    // Method to count vowels
    public int countVowels() {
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

// Main class
public class TextTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        // Create object
        TextAnalyzer analyzer = new TextAnalyzer(input);

        // Use object methods
        System.out.println("Characters: " + analyzer.countCharacters());
        System.out.println("Words: " + analyzer.countWords());
        System.out.println("Vowels: " + analyzer.countVowels());

        sc.close();
    }
}
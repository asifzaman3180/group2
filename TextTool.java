/**
 * TextAnalyzer class performs basic text analysis operations.
 * It provides methods to count characters, words, and vowels in a given text.
 */
import java.util.Scanner;

// Class that represents text analysis
class TextAnalyzer {
    private String text; // Stores the input text

    /**
     * Constructor to initialize text
     * @param text the input sentence provided by user
     */
    public TextAnalyzer(String text) {
        this.text = text;
    }

    /**
     * Counts total number of characters in the text
     * @return number of characters
     */
    public int countCharacters() {
        return text.length();
    }

    /**
     * Counts total number of words in the text
     * Handles extra spaces properly
     * @return number of words
     */
    public int countWords() {
        String trimmed = text.trim();

        if (trimmed.isEmpty()) {
            return 0;
        }jgjgj

        return trimmed.split("\\s+").length;
    }

    /**
     * Counts total number of vowels in the text
     * Vowels considered: a, e, i, o, u (case-insensitive)
     * @return number of vowels
     */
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

/**
 * Main class to run the program.
 * It takes user input and displays analysis results.
 */
public class TextTool {

    /**
     * Main method - entry point of the program
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String input = sc.nextLine();

        // Create TextAnalyzer object
        TextAnalyzer analyzer = new TextAnalyzer(input);

        // Display results
        System.out.println("Characters: " + analyzer.countCharacters());
        System.out.println("Words: " + analyzer.countWords());
        System.out.println("Vowels: " + analyzer.countVowels());

        sc.close(); // Close scanner to prevent resource leak
    }
}
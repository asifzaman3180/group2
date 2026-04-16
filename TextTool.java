import java.util.Scanner;

/**
  The TextAnalyzer class provides methods to analyze a given sentence.
  It can count characters, words, and vowels.

 */
class TextAnalyzer {
    private String sentence;

    /**
      Constructor to initialize the TextAnalyzer with a sentence.
     */
    public TextAnalyzer(String sentence) {
        this.sentence = sentence;
    }

    /**
      Counts the total number of characters in the sentence.
      
     */
    public int getCharacterCount() {
        return sentence.length();
    }

    /**
      Counts the total number of words in the sentence.
     Words are separated by whitespace.
     
     @return The number of words.
     */
    public int getWordCount() {
        if (sentence.trim().isEmpty()) return 0;
        return sentence.trim().split("\\s+").length;
    }

    /**
     * Counts the total number of vowels (both uppercase and lowercase).
      
      @return The number of vowels.
     */
    public int getVowelCount() {
        int count = 0;
        for (char c : sentence.toCharArray()) {
            if ("aeiouAEIOU".indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }
}

/**
  The TextTool class is the entry point of the program.
  It takes user input, creates a TextAnalyzer object, and prints analysis results.
 */
public class TextTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter sentence:");
        String input = sc.nextLine();

        // Create analyzer object
        TextAnalyzer analyzer = new TextAnalyzer(input);

        // Display results
        System.out.println("Characters: " + analyzer.getCharacterCount());
        System.out.println("Words: " + analyzer.getWordCount());
        System.out.println("Vowels: " + analyzer.getVowelCount());

        sc.close();
    }
}
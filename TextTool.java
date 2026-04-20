import java.util.Scanner;

public class TextTool {
    private String text;

    
    // Constructor
    public TextTool(String text) {
        this.text = text;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter sentence:");
        String input = scanner.nextLine();

        // Object creation
        TextTool tool = new TextTool(input);

        // Accessing methods through the object
        System.out.println("Characters: " + tool.countCharacters());
        System.out.println("Words: " + tool.countWords());
        System.out.println("Vowels: " + tool.countVowels());
        
        scanner.close();
    }

    // Method for characters
    public int countCharacters() {
        int charCount = 0;
        for(int i = 0; i < text.length(); i++) {
            charCount = charCount + 1;
        }
        return charCount;
    }

    // Method for words
    public int countWords() {
        int wordCount = 0;
        if(text.length() > 0)
            wordCount = 1;

        for(int i = 0; i < text.length(); i++) {
            if(text.charAt(i) == ' ')
                wordCount = wordCount + 1;
        }
        return wordCount;
    }

    // Method for vowels
    public int countVowels() {
        int vowelCount = 0;
        for(int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if(c == 'a') vowelCount++;
            else if(c == 'e') vowelCount++;
            else if(c == 'i') vowelCount++;
            else if(c == 'o') vowelCount++;
            else if(c == 'u') vowelCount++;
            else if(c == 'A') vowelCount++;
            else if(c == 'E') vowelCount++;
            else if(c == 'I') vowelCount++;
            else if(c == 'O') vowelCount++;
            else if(c == 'U') vowelCount++;
        }
        return vowelCount;
    }
}

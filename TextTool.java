import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter sentence:");
        String sentence = sc.nextLine();

        System.out.println("Characters: " + countCharacters(sentence));
        System.out.println("Words: " + countWords(sentence));
        System.out.println("Vowels: " + countVowels(sentence));
    }

    // Method to count characters
    public static int countCharacters(String text) {
        return text.length();
    }

    // Method to count words
    public static int countWords(String text) {
        int count = 0;
        if (text.length() > 0) {
            count = 1;
            for (int i = 0; i < text.length(); i++) {
                if (text.charAt(i) == ' ') {
                    count++;
                }
            }
        }
        return count;
    }

    // Method to count vowels
    public static int countVowels(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||
                c=='A'||c=='E'||c=='I'||c=='O'||c=='U') {
                count++;
            }
        }
        return count;
    }
}
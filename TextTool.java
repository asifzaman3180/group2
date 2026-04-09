import java.util.Scanner;

public class TextTool {

    // count characters
    static int countCharacters(String sentence) {
        return sentence.length();
    }

    // count words
    static int countWords(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return 0;
        }

        int words = 1;
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == ' ') {
                words++;
            }
        }
        return words;
    }

    // count vowels
    static int countVowels(String sentence) {
        int vowels = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);

            if ("aeiouAEIOU".indexOf(ch) != -1) {
                vowels++;
            }
        }

        return vowels;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter sentence:");
        String sentence = input.nextLine();

        int characters = countCharacters(sentence);
        int words = countWords(sentence);
        int vowels = countVowels(sentence);

        System.out.println("Total Characters: " + characters);
        System.out.println("Total Words: " + words);
        System.out.println("Total Vowels: " + vowels);

        input.close();
    }
}
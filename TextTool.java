import java.util.Scanner;

public class TextTool {

    // count characters of the sentence
    static int countCharacters(String sentence) {
        return sentence.length();
    }

    // count words in the sentence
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

    // count vowels in the sentence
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
        //main function
        Scanner input = new Scanner(System.in);

        System.out.println("Enter sentence:");
        String sentence = input.nextLine();

        int characters = countCharacters(sentence);
        int words = countWords(sentence);
        int vowels = countVowels(sentence);

        //show outputs in the code
        System.out.println("Total Characters: " + characters);
        System.out.println("Total Words: " + words);
        System.out.println("Total Vowels: " + vowels);

        input.close();
    }
}//2312176121
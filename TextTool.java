import java.util.Scanner;

class TextAnalyzer {
    private String sentence;

    public TextAnalyzer(String sentence) {
        this.sentence = sentence;
    }

    public int getCharacterCount() {
        return sentence.length();
    }

    public int getWordCount() {
        if (sentence.trim().isEmpty()) return 0;
        return sentence.trim().split("\\s+").length;
    }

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

public class TextTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter sentence:");
        String input = sc.nextLine();

        TextAnalyzer analyzer = new TextAnalyzer(input);

        System.out.println("Characters: " + analyzer.getCharacterCount());
        System.out.println("Words: " + analyzer.getWordCount());
        System.out.println("Vowels: " + analyzer.getVowelCount());
    }
}
write proper documentation 
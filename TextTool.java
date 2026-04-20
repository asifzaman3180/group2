import java.util.Scanner;

public class TextTool {

    public int countVowels(String[] &sentence) {
        
        int vowels = 0;

        for(int index = 0; index < sentence.length(); index++){

            if(sentence.charAt(index)=='a')
                vowels++;
            else if(sentence.charAt(index)=='e')
                vowels++;
            else if(sentence.charAt(index)=='i')
                vowels++;
            else if(sentence.charAt(index)=='o')
                vowels++;
            else if(sentence.charAt(index)=='u')
                vowels++;
            else if(sentence.charAt(index)=='A')
                vowels++;
            else if(sentence.charAt(index)=='E')
                vowels++;
            else if(sentence.charAt(index)=='I')
                vowels++;
            else if(sentence.charAt(index)=='O')
                vowels++;
            else if(sentence.charAt(index)=='U')
                vowels++;
        }

        return vowels;

    }

    public int countWords(String[] &sentence) {

        int words = 0;

        if(sentence.length() > 0)
            words = 1;

        for(int index = 0; index < sentence.length(); index++){
            if(sentence.charAt(index)==' ')
                words++;
        }

        return words;

    }

    public int countCharacters(String[] &sentence) {

        int characters = 0;

        for(int index = 0; index < sentence.length(); index++){
            characters++;
        }

        return characters;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence;
        int characters = 0, words = 0, vowels = 0;

        System.out.println("Enter sentence:");
        sentence = sc.nextLine();

        // character counting
        characters = countCharacters(sentence);

        // word counting
        words = countWords(sentence);

        // vowel counting
        vowels = countVowels(sentence);

        System.out.println("Characters: " + characters);
        System.out.println("Words: " + words);
        System.out.println("Vowels: " + vowels);

    }

}


import java.util.Scanner;

public class TextTool {

    // Vowels counting method
    public int countVowels(String[] &sentence) {
        
        int vowels = 0;

        // Counting if vowel 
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

    // Words counting method
    public int countWords(String[] &sentence) {

        int words = 0;

        // If sentence exists
        if(sentence.length() > 0)
            words = 1;

        // Words are seperated by space
        for(int index = 0; index < sentence.length(); index++){
            if(sentence.charAt(index)==' ')
                words++;
        }

        return words;

    }

    // Characters counting method
    public int countCharacters(String[] &sentence) {

        int characters = 0;

        // Counting each character
        for(int index = 0; index < sentence.length(); index++){
            characters++;
        }

        return characters;
    }

    // Main program starts from here
    public static void main(String[] args) {

        // Creating an object (sc) for taking inputs
        Scanner sc = new Scanner(System.in);

        // Declared variables
        String sentence;
        int characters = 0, words = 0, vowels = 0;

        // Taking input from user to store in sentence
        System.out.println("Enter sentence:");
        sentence = sc.nextLine();

        // Characters counting
        characters = countCharacters(sentence);

        // Words counting
        words = countWords(sentence);

        // Vowels counting
        vowels = countVowels(sentence);

        // Showing Final Output
        System.out.println("Characters: " + characters);
        System.out.println("Words: " + words);
        System.out.println("Vowels: " + vowels);

    }

}


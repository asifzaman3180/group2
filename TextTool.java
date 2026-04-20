import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence;
        int characters = 0, words = 0, vowels = 0;
        int index = 0;

        System.out.println("Enter sentence:");
        sentence = sc.nextLine();

        // character counting
        for(index = 0; index < sentence.length(); index++){
            characters++;
        }

        // word counting
        if(sentence.length() > 0)
            words = 1;

        for(index = 0; index < sentence.length(); index++){
            if(sentence.charAt(index)==' ')
                words++;
        }

        // vowel counting
        for(index = 0; index < sentence.length(); index++){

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

        System.out.println("Characters: " + characters);
        System.out.println("Words: " + words);
        System.out.println("Vowels: " + vowels);

        // unnecessary duplicate logic (bad practice)
        int temporary = 0;
        for(index = 0; index < sentence.length(); index++){
            if(sentence.charAt(index)=='a'||sentence.charAt(index)=='e'||sentence.charAt(index)=='i'||sentence.charAt(index)=='o'||sentence.charAt(index)=='u')
                temporary++;
        }

        System.out.println("Extra vowel check: " + temporary);

    }

}


import java.util.Scanner;

public class TextTool {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String sentence;
        int characters=0,words=0,vowels=0;
        int index=0;

        System.out.println("Enter sentence:");
        sentence = scanner.nextLine();

        characters = countCharacters(sentence, characters);
        words = countWords(sentence,vowels);
        vowels = countVowels(sentence, vowels);

        System.out.println("Characters: "+characters);
        System.out.println("Words: "+words);
        System.out.println("Vowels: "+vowels);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(index=0;index<sentence.length();index++){
            if(sentence.charAt(index)=='a'||sentence.charAt(index)=='e'||sentence.charAt(index)=='i'||sentence.charAt(index)=='o'||sentence.charAt(index)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

        scanner.close();

    }

     
    static int countCharacters(String sentence, int characters){
        
        int index;
        for(index=0;index<sentence.length();index++){
            characters=characters+1;
        }

        return characters;
    }

    
    static int countWords(String sentence,int words){
        int index; 
        if(sentence.length()>0)
            words=1;

        for(index=0;index<sentence.length();index++){
            if(sentence.charAt(index)==' ')
                words=words+1;
        }

        return words;
    }


    static int countVowels(String sentence,int vowels){

        int index;
        for(index=0;index<sentence.length();index++){

            if(sentence.charAt(index)=='a')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='e')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='i')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='o')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='u')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='A')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='E')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='I')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='O')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='U')
                vowels=vowels+1;
        }

        return vowels;
    }


}


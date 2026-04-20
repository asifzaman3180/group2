import java.util.Scanner;

public class TextTool {

    
    public static int character_counting(String sentence){
        int i;
        int character=0;
        for(i=0;i<sentence.length();i++){
            character=character+1;
        }
        return character;
    }

    public static int word_counting(String sentence){
        int i;
        int word = 0;
        if(sentence.length()>0)
            word=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word=word+1;
        }
        return word;
    }
    public static int vowel_counting(String sentence){
        int i;
        int vowel = 0;
        for(i=0;i<sentence.length();i++){

            if(sentence.charAt(i)=='a')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='e')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='i')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='o')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='u')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='A')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='E')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='I')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='O')
                vowel=vowel+1;
            else if(sentence.charAt(i)=='U')
                vowel=vowel+1;

        }
        return vowel;
    }
    public static int Extra_vowel(String sentence){
        int i;
        int temp=0;
        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u')
                temp++;
        }
        return temp;
    }
    public static void main(String[] args) {

        Scanner text = new Scanner(System.in);

        String sentence;
        int character,word,vowel;

        System.out.println("Enter sentence:");
        sentence = text.nextLine();

        character = character_counting( sentence);
        word = word_counting( sentence);
        vowel = vowel_counting( sentence);



        System.out.println("Characters: "+character);
        System.out.println("Words: "+word);
        System.out.println("Vowels: "+vowel);

        int temp;
        temp = Extra_vowel( sentence);
        
        System.out.println("Extra vowel check: "+temp);

    }


}


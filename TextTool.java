import java.util.Scanner;

public class TextTool {

    public static void TextTool(){
        Scanner sc = new Scanner(System.in);

        String sentence;
        int character_count, word_count,vowel_count;
        int i=0;

        System.out.println("Enter sentence:");
        sentence = sc.nextLine();
        
    }

    public static int characters(String sentence){
        int i=0;
        int character_count =0;
        for(i=0;i<sentence.length();i++){
            character_count=character_count+1;
        }
        return character_count ;

    }

    public static int words(String sentence){
        int i=0;
        int word_count =0;
        if (sentence.length()>0)
            word_count=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word_count=word_count+1;
        }
        return word_count ;

    }

    public static int vowels(String sentence){
        for(i=0;i<sentence.length();i++){

            if(sentence.charAt(i)=='a')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='e')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='i')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='o')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='u')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='A')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='E')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='I')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='O')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='U')
                vowel_count=vowel_count+1;

        }

        return vowel_count;
    }

    public static void main(String[] args) {

        TextTool obj = new TextTool();

        System.out.println("Characters: "+obj.characters());
        System.out.println("Words: "+ obj.words);
        System.out.println("Vowels: "+obj.vowels);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

    }

}


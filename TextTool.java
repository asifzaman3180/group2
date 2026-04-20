import java.util.Scanner;

public class Counting {
     //constructor
    public static void Counting(){
        Scanner sc = new Scanner(System.in);

        String sentence;
        int character_count, word_count,vowel_count;
        int i=0;

        System.out.println("Enter sentence:");
        sentence = sc.nextLine();
        
    }

    //counting characters
    public static int characters(){
        int i=0;
        int character_count =0;
        for(i=0;i<sentence.length();i++){
            character_count=character_count+1;
        }
        
         return character_count;
    }
    
    //counting words
    public static int words(){
        int i=0;
        int word_count =0;
        if (sentence.length()>0)
            word_count=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word_count=word_count+1;
        }
        System.out.println("word count:"+word_count) ;
         return word_count;
    }

    //counting vowels
    public static int vowels(){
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
}

//main class
public class TextTool{
    public static void main(String[] args) {

        Counting obj = new Counting();//creating object

        System.out.println("Characters: "+obj.characters());//fatching results
        System.out.println("Words: "+ obj.words());//fatching results
        System.out.println("Vowels: "+obj.vowels());//ftching results

        
    }
}




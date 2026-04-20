import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String sentence;

        System.out.println("Enter sentence:");
        sentence = input.nextLine();

        countCharecter(sentence);
        countWords(sentence);
        countVowels(sentence);

       

       


        

    }
    
    public static void countCharecter(String sentence){
        int charecter=0;
        int i=0;

        // character counting
        for(i=0;i<sentence.length();i++){
            charecter=charecter+1;
        }
        System.out.println("Characters: "+charecter);
    }
    public static void countWords(String sentence){
        int words=0;
        int i=0;

         // word counting
        if(sentence.length()>0)
            words=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                words=words+1;
        }

        System.out.println("Words: "+words);

    }
    public static void countVowels(String sentence){
        int vowels=0;
        int i=0;

         // vowel counting
        for(i=0;i<sentence.length();i++){

            if(sentence.charAt(i)=='a')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='e')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='i')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='o')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='u')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='A')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='E')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='I')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='O')
                vowels=vowels+1;
            else if(sentence.charAt(i)=='U')
                vowels=vowels+1;
        }
        System.out.println("Vowels: "+vowels);

    }

}


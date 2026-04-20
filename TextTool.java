import java.util.Scanner;

public class TextTool{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String  sentence;

        System.out.println("Enter sentence:");
        sentence = scanner.nextLine();

        // character counter
        int char_count = Char_counter(sentence);

        // word counter method
        int word_count = Word_counter(sentence);

        // vowel counter method
        int vowel_count = Vowel_counter(sentence);
        //printing result
        System.out.println("Characters: "+char_count);
        System.out.println("Words: "+word_count);
        System.out.println("Vowels: "+vowel_count);

    }
    // Method for counting Words
    static int Word_counter(String sentence){
        int word_count= 0 ;
        //setting word count to 1 if the string is not empty
        if(!sentence.isEmpty())
            word_count = 1;

        for(int i =0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word_count ++;
        }
        return word_count;
    }
    // Method for counting character
    static  int Char_counter(String sentence){
        int char_count = 0;
        for(int i=0;i<sentence.length();i++){
            char_count++;
        }
        return char_count;
    }
    //Method for counting Vowels
    static int Vowel_counter(String sentence){
        int vowel_count = 0;
        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u' ||
                    sentence.charAt(i)=='A'||sentence.charAt(i)=='E'||sentence.charAt(i)=='I'||sentence.charAt(i)=='O'||sentence.charAt(i)=='U')
                vowel_count++;
        }
        return vowel_count;
    }
}


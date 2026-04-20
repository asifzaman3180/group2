import java.util.Scanner;

public class TextTool {
public class TextTool{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String  sentence;

        System.out.println("Enter sentence:");
@@ -18,15 +19,16 @@ public static void main(String[] args) {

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

@@ -36,13 +38,15 @@ static int Word_counter(String sentence){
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
@@ -52,6 +56,5 @@ static int Vowel_counter(String sentence){
        }
        return vowel_count;
    }

}
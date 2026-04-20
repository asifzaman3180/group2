import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int char_count =0,word_count= 0,vowel_count =0;
        String  sentence;

        System.out.println("Enter sentence:");
        sentence = scanner.nextLine();

        // character counter
        char_count = Char_counter(sentence);

        // word counter method
        word_count = Word_counter(sentence);

        // vowel counter method
        vowel_count = Vowel_counter(sentence);

        System.out.println("Characters: "+char_count);
        System.out.println("Words: "+word_count);
        System.out.println("Vowels: "+vowel_count);


    }
    static int Word_counter(String sentence){
        int word_count= 0 ;
        if(!sentence.isEmpty())
            word_count = 1;

        for(int i =0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word_count ++;
        }
        return word_count;
    }
    static  int Char_counter(String sentence){
        int char_count = 0;
        for(int i=0;i<sentence.length();i++){
            char_count++;
        }
        return char_count;
    }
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


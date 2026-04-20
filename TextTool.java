import java.util.Scanner;
public class TextTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sentence;
        int char_count=0,word_count=0,vowel_count=0;

        System.out.println("Enter sentence:");
        sentence = sc.nextLine();

        // character counting
        for(int i=0;i<sentence.length();i++){
            char_count++;
        }

        // word counting
        if(sentence.length()>0)
            word_count=1;

        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word_count++;
        }

        // vowel counting
        for(int i=0;i<sentence.length();i++){

            if(sentence.charAt(i)=='a')
                vowel_count++;
            else if(sentence.charAt(i)=='e')
                vowel_count++;
            else if(sentence.charAt(i)=='i')
                vowel_count++;
            else if(sentence.charAt(i)=='o')
                vowel_count++;
            else if(sentence.charAt(i)=='u')
                vowel_count++;
            else if(sentence.charAt(i)=='A')
                vowel_count++;
            else if(sentence.charAt(i)=='E')
                vowel_count++;
            else if(sentence.charAt(i)=='I')
                vowel_count++;
            else if(sentence.charAt(i)=='O')
                vowel_count++;
            else if(sentence.charAt(i)=='U')
                vowel_count++;

        }

        System.out.println("Characters: "+char_count);
        System.out.println("Words: "+word_count);
        System.out.println("Vowels: "+vowel_count);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

    }

}


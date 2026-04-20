import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence;
        int character_count, word_count,vowel_count;
        int i=0;

        System.out.println("Enter sentence:");
        s = sc.nextLine();

        // character counting
        for(i=0;i<s.length();i++){
            a=a+1;
        }

        // word counting
        if(s.length()>0)
            b=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word_count=word_count+1;
        }

        // vowel counting
        for(i=0;i<s.length(); i++){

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

        System.out.println("Characters: "+a);
        System.out.println("Words: "+b);
        System.out.println("Vowels: "+c);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(i=0;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

    }

}


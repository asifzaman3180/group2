import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner Sentence_for_count = new Scanner(System.in);

        String sentence;
        int CHERECTER=0,wordss=0,Vowelss=0;
        int i=0;

        System.out.println("Enter sentence:");
        sentence = Sentence_for_count.nextLine();

        // character counting
        for(i=0;i<sentence.length();i++){
            CHERECTER=CHERECTER+1;
        }

        // word counting
        if(sentence.length()>0)
            wordss=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                wordss=wordss+1;
        }

        // vowel counting
        for(i=0;i<sentence.length();i++){

            if(sentence.charAt(i)=='a')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='e')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='i')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='o')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='u')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='A')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='E')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='I')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='O')
                Vowelss=Vowelss+1;
            else if(sentence.charAt(i)=='U')
                Vowelss=Vowelss+1;

        }

        System.out.println("Characters: "+CHERECTER);
        System.out.println("Words: "+wordss);
        System.out.println("Vowels: "+Vowelss);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

    }

}


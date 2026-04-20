import java.util.Scanner;
 
public class TextTool {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String sentence;
        int character=0,word=0,vowel=0;
        int i=0;

        System.out.println("Enter sentence:");
        sentence = scanner.nextLine();

        // character counting
        for(i=0;i<sentence.length();i++){
            character=character+1;
        }

        // word counting
        if(sentence.length()>0)
            word=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word=word+1;
        }

        // vowel counting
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

        System.out.println("Characters: "+character);
        System.out.println("Words: "+word);
        System.out.println("Vowels: "+vowel);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

    }

}


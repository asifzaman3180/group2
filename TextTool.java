import java.util.Scanner;

public class TextTool {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String sentence;
        int characters=0,words=0,vowels=0;
        int i=0;

        System.out.println("Enter sentence:");
        sentence = scanner.nextLine();

        // character counting
        for(i=0;i<sentence.length();i++){
            characters=characters+1;
        }

        // word counting
        if(sentence.length()>0)
            words=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                words=words+1;
        }
 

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

        System.out.println("Characters: "+characters);
        System.out.println("Words: "+words);
        System.out.println("Vowels: "+vowels);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

        scanner.close();

    }

}


import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String s;
        int charCount=0,wordCount=0,vowelCount=0;
        int i=0;

        System.out.println("Enter sentence:");
        s = scanner.nextLine();

        // character counting
        for(i=0;i<s.length();i++){
            charCount=charCount+1;
        }

        // word counting
        if(s.length()>0)
            wordCount=1;

        for(i=0;i<s.length();i++){
            if(s.charAt(i)==' ')
                wordCount=wordCount+1;
        }

        // vowel counting
        for(i=0;i<s.length();i++){

            if(s.charAt(i)=='a')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='e')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='i')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='o')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='u')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='A')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='E')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='I')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='O')
                vowelCount = vowelCount+1;
            else if(s.charAt(i)=='U')
                vowelCount = vowelCount+1;

        }

        System.out.println("Characters: "+charCount);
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


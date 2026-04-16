import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String sentence;
        int sentanceLength=0,wordCount=0,vowelCount=0;
        int extra_VowelCount=0;

        System.out.println("Enter sentence:");
        sentence = sc.nextLine();

        // character counting
        for(extra_VowelCount=0;extra_VowelCount<sentence.length();extra_VowelCount++){
            sentanceLength=sentanceLength+1;
        }

        // word counting
        if(sentence.length()>0)
            wordCount=1;

        for(extra_VowelCount=0;extra_VowelCount<sentence.length();extra_VowelCount++){
            if(sentence.charAt(extra_VowelCount)==' ')
                wordCount=wordCount+1;
        }

        // vowel counting
        for(extra_VowelCount=0;extra_VowelCount<sentence.length();extra_VowelCount++){

            if(sentence.charAt(extra_VowelCount)=='a')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='e')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='i')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='o')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='u')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='A')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='E')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='I')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='O')
                vowelCount=vowelCount+1;
            else if(sentence.charAt(extra_VowelCount)=='U')
                vowelCount=vowelCount+1;

        }

        System.out.println("Characters: "+sentanceLength);
        System.out.println("Words: "+wordCount);
        System.out.println("Vowels: "+vowelCount);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(extra_VowelCount=0;extra_VowelCount<sentence.length();extra_VowelCount++){
            if(sentence.charAt(extra_VowelCount)=='a'||sentence.charAt(extra_VowelCount)=='e'||sentence.charAt(extra_VowelCount)=='i'||sentence.charAt(extra_VowelCount)=='o'||sentence.charAt(extra_VowelCount)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

    }

}


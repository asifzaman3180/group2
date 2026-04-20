import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner text = new Scanner(System.in);

        String sentence;
        int a=0,b=0,c=0;
        int i=0;

        System.out.println("Enter sentence:");
        sentence = text.nextLine();

        // character counting
        for(i=0;i<sentence.length();i++){
            a=a+1;
        }

        // word counting
        if(sentence.length()>0)
            b=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                b=b+1;
        }

        // vowel counting
        for(i=0;i<sentence.length();i++){

            if(sentence.charAt(i)=='a')
                c=c+1;
            else if(sentence.charAt(i)=='e')
                c=c+1;
            else if(sentence.charAt(i)=='i')
                c=c+1;
            else if(sentence.charAt(i)=='o')
                c=c+1;
            else if(sentence.charAt(i)=='u')
                c=c+1;
            else if(sentence.charAt(i)=='A')
                c=c+1;
            else if(sentence.charAt(i)=='E')
                c=c+1;
            else if(sentence.charAt(i)=='I')
                c=c+1;
            else if(sentence.charAt(i)=='O')
                c=c+1;
            else if(sentence.charAt(i)=='U')
                c=c+1;

        }

        System.out.println("Characters: "+a);
        System.out.println("Words: "+b);
        System.out.println("Vowels: "+c);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

    }

}


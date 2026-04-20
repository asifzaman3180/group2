import java.util.Scanner;

public class TextTool {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s;
        int a=0,b=0,c=0;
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

        for(i=0;i<s.length();i++){
            if(s.charAt(i)==' ')
                b=b+1;
        }
 
        
        // vowel counting
        for(i=0;i<s.length();i++){

            if(s.charAt(i)=='a')
                c=c+1;
            else if(s.charAt(i)=='e')
                c=c+1;
            else if(s.charAt(i)=='i')
                c=c+1;
            else if(s.charAt(i)=='o')
                c=c+1;
            else if(s.charAt(i)=='u')
                c=c+1;
            else if(s.charAt(i)=='A')
                c=c+1;
            else if(s.charAt(i)=='E')
                c=c+1;
            else if(s.charAt(i)=='I')
                c=c+1;
            else if(s.charAt(i)=='O')
                c=c+1;
            else if(s.charAt(i)=='U')
                c=c+1;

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


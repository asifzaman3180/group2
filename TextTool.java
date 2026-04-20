import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String str;
        int a=0,b=0,c=0;
        int i=0;

        System.out.println("Enter sentence:");
        str = scan.nextLine();

        // character counting
        for(i=0;i<str.length();i++){
            a=a+1;
        }

        // word counting
        if(str.length()>0)
            b=1;

        for(i=0;i<str.length();i++){
            if(str.charAt(i)==' ')
                b=b+1;
        }

        // vowel counting
        for(i=0;i<str.length();i++){

            if(str.charAt(i)=='a')
                c=c+1;
            else if(str.charAt(i)=='e')
                c=c+1;
            else if(str.charAt(i)=='i')
                c=c+1;
            else if(str.charAt(i)=='o')
                c=c+1;
            else if(str.charAt(i)=='u')
                c=c+1;
            else if(str.charAt(i)=='A')
                c=c+1;
            else if(str.charAt(i)=='E')
                c=c+1;
            else if(str.charAt(i)=='I')
                c=c+1;
            else if(str.charAt(i)=='O')
                c=c+1;
            else if(str.charAt(i)=='U')
                c=c+1;

        }

        System.out.println("Characters: "+a);
        System.out.println("Words: "+b);
        System.out.println("Vowels: "+c);

        // unnecessary duplicate logic (bad practice)
        int vaoul_count=0;
        for(i=0;i<str.length();i++){
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u')
                vaoul_count++;
        }


        System.out.println("Extra vowel check: "+vaoul_count);

	scan.close();
    }

}



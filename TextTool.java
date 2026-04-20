import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String str;
        int char_count=0,word_count=0,vow_count=0;
        int i=0;

        System.out.println("Enter sentence:");
        str = sc.nextLine();

        // character counting
        for(i=0;i<str.length();i++){
            char_count=char_count+1;
        }

        // word counting
        if(str.length()>0)
            word_count=1;

        for(i=0;i<str.length();i++){
            if(str.charAt(i)==' ')
                word_count=word_count+1;
        }

        // vowel counting
        for(i=0;i<str.length();i++){
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'||str.charAt(i)=='A'||str.charAt(i)=='E'||str.charAt(i)=='I'||str.charAt(i)=='O'||str.charAt(i)=='U')
                vow_count++;
        }
        System.out.println("Characters: "+char_count);
        System.out.println("Words: "+word_count);
        System.out.println("Vowels: "+vow_count);
        

    }

}


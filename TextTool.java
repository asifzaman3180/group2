import java.util.Scanner;
public class TextTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String sentence;
        int char_count=0,word_count=0,vowel_count=0;

        System.out.println("Enter sentence:");
        sentence = sc.nextLine();

        char_count=charCount(sentence);  // character counting
        word_count=wordCount(sentence);  // word counting
        vowel_count=vowelCount(sentence); // vowel counting

        System.out.println("Characters: "+char_count);
        System.out.println("Words: "+word_count);
        System.out.println("Vowels: "+vowel_count);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        String vow="aeiou";
        for(char ch : sentence.toCharArray()){
            if(vow.contains(String.valueOf(ch)))
                temp++;
        }
        System.out.println("Extra vowel check(small letter): "+temp);
    }

    static int vowelCount(String str){
          String vowel="aeiouAEIOU";
          int count=0;
          for(char ch : str.toCharArray()){
             if(vowel.contains(String.valueOf(ch)))
                count++;
          }
          return count;
    }

    static int charCount(String str){
        int cnt=0;
        for(char ch : str.toCharArray()){
            if(ch!=' ') cnt++;
        }
        return cnt;
    }
    
    static int wordCount(String str){
        int count=0;
        if(str.length()>0) count++;
        for(char ch : str.toCharArray()){
            if(ch==' ') count++;
        }
        return count;
    }
}


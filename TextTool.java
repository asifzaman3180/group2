import java.util.Scanner;

//method for character counting
void char_count(String str){
     // character counting
     int Characters = 0;
        for (i = 0; i < str.length(); i++) {
            Characters = Characters + 1;
        }
        //printing the number of character
          System.out.println("Characters: " + Characters);
}
//method for word count
void word_count(String str){
    int words=0;
    //word counting.
      if (str.length() > 0)
            Words = 1;

        for (i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ')
                Words = Words + 1;
        }
        //printing the number of words
          System.out.println("Words: " + Words);

}
//method for vowel count
 void vowel_count(String str){
    int Vowels = 0;
    
        // vowel counting
        for (i = 0; i < str.length(); i++) {

            if (str.charAt(i) == 'a')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'e')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'i')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'o')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'u')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'A')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'E')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'I')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'O')
                Vowels = Vowels + 1;
            else if (str.charAt(i) == 'U')
                Vowels = Vowels + 1;

        }
        //printing the number of vowel
        System.out.println("Vowels: " + Vowels);
}

//main class
public class TextTool {

    public static void main(String[] args) {
        //creating object
        Scanner scann = new Scanner(System.in);
        
        //variable declare
        String str;
        int i = 0;
       
        //input sentence
        System.out.println("Enter sentence:");
         str = scann.nextLine();
        
        //method calling 
        Char_count(str);
        word_count(str);
        vowel_count(str);

    }

}

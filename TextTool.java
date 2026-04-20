import java.util.Scanner;

public static int countCharacters(String sentence)
{
    return sentence.length();
}

public static int countWords(String sentence)
{

    if(sentence.length()>0)
            word=1;

        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word=word+1;
        }
        return word;
}
public static int countVowels(String sentence)
{
   for(int i=0;i<sentence.length();i++){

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
        return vowel;
}

public static void print()
{
        System.out.println("Characters: "+character);
        System.out.println("Words: "+word);
        System.out.println("Vowels: "+vowel);
}
public class TextTool {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String sentence;
        System.out.println("Enter sentence:");
        sentence = scanner.nextLine();

        int character =TextTool.coutCharacters( sentence);
        int word = TextTool.countWords( sentence); 
        int vowel = TextTool.countVowels( sentence);

        print();
    }

}


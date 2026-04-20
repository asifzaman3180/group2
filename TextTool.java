import java.util.Scanner;

public class TextTool {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter sentence:");
        String input = scanner.nextLine();

        System.out.println("Characters: " + countCharacters(input));
        System.out.println("Words: " + countWords(input));
        System.out.println("Vowels: " + countVowels(input));
        
        scanner.close();
    }

    public static int countCharacters(String s) {
	int charCount = 0;
        for(int i=0;i<s.length();i++){
            charCount=charCount+1;
	}
	return charCount;
    }

    public static int countWords(String s) {
	int wordCount = 0;
        if(s.length()>0)
            wordCount=1;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==' ')
                wordCount=wordCount+1;
        }
	return wordCount;
    }

    public static int countVowels(String s) {
        int vowelCount = 0;
        for(int i=0;i<s.length();i++){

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
        return vowelCount;
    }
}

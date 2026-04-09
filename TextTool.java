import java.util.Scanner;

//messy code
public class TextTool {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String str;
        int Characters = 0, Words = 0, Vowels = 0;
        int i = 0;

        System.out.println("Enter sentence:");
         str = scan.nextLine();

        // character counting
        for (i = 0; i < str.length(); i++) {
            Characters = Characters + 1;
        }

        // word counting
        if (str.length() > 0)
            Words = 1;

        for (i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ')
                Words = Words + 1;
        }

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

        System.out.println("Characters: " + Characters);
        System.out.println("Words: " + Words);
        System.out.println("Vowels: " + Vowels);

        // unnecessary duplicate logic (bad practice)
        int temp = 0;
        for (i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                    || str.charAt(i) == 'u')
                temp++;
        }

        System.out.println("Extra vowel check: " + temp);

    }

}

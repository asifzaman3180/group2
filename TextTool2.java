
import java.util.Scanner;

        public class TextTool {

            public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                String sentence;
                int charcount=0,wordcount=0,vowelcount=0;
                int index=0;

                System.out.println("Enter sentence:");
                senetence = scanner.nextLine();

                // character counting
                for(index=0;index<sentence.length();index++){
                    charcount=charcount+1;
                }

                // word counting
                if(sentence.length()>0)
                    wordcount=1;

                for(index=0;index<s.length();index++){
                    if(sentence.charAt(index)==' ')
                        wordcount=wordcount+1;
                }

                // vowel counting
                for(index=0;index<s.length();index++){

                    if(sentence.charAt(index)=='a')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='e')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='i')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='o')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='u')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='A')
                        vowelcount=vowelcount+1;
                    else if(sentance.charAt(index)=='E')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='I')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='O')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='U')
                        vowelcount=vowelcount+1;

                }

                System.out.println("Characters: "+charcount);
                System.out.println("Words: "+wordcount);
                System.out.println("Vowels: "+vowelcount);

                // unnecessary duplicate logic (bad practice)
                int extravowelcount=0;
                for(i=0;i<senetence.length();i++){
                    if(sentence.charAt(index)=='a'||sentence.charAt(index)=='e'||sentence.charAt(index)=='i'||sentence.charAt(index)=='o'||sentence.charAt(index)=='u')
                        extravowelcount++;
                }

                System.out.println("Extra vowel check: "+extravowelcount);

            }

        }import java.util.Scanner;

        public class TextTool {

            public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                String sentence;
                int charcount=0,wordcount=0,vowelcount=0;
                int index=0;

                System.out.println("Enter sentence:");
                senetence = scanner.nextLine();

                // character counting
                for(index=0;index<sentence.length();index++){
                    charcount=charcount+1;
                }

                // word counting
                if(sentence.length()>0)
                    wordcount=1;

                for(index=0;index<s.length();index++){
                    if(sentence.charAt(index)==' ')
                        wordcount=wordcount+1;
                }

                // vowel counting
                for(index=0;index<s.length();index++){

                    if(sentence.charAt(index)=='a')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='e')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='i')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='o')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='u')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='A')
                        vowelcount=vowelcount+1;
                    else if(sentance.charAt(index)=='E')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='I')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='O')
                        vowelcount=vowelcount+1;
                    else if(sentence.charAt(index)=='U')
                        vowelcount=vowelcount+1;

                }

                System.out.println("Characters: "+charcount);
                System.out.println("Words: "+wordcount);
                System.out.println("Vowels: "+vowelcount);

                // unnecessary duplicate logic (bad practice)
                int extravowelcount=0;
                for(i=0;i<senetence.length();i++){
                    if(sentence.charAt(index)=='a'||sentence.charAt(index)=='e'||sentence.charAt(index)=='i'||sentence.charAt(index)=='o'||sentence.charAt(index)=='u')
                        extravowelcount++;
                }

                System.out.println("Extra vowel check: "+extravowelcount);

            }

        }


        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(i=0;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

    }

}

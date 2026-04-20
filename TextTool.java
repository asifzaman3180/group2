import java.util.Scanner;

//DIdnt add OOP STUCTURES
public class TextTool {


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in); // fixed scanner name

        String sentence;// s named to sentence
        /*a named as characters,
        b named as words,
        c named as vowels and
        i named as index */
        int characters=0,words=0,vowels=0; 
        int index=0;

        System.out.println("Enter sentence:"); //taking input as sentence
        sentence = scanner.nextLine();
        //method called for countinh charachters in the sentence
        characters = countCharacters(sentence, characters);

        //method called for countinng words in the sentence
        words = countWords(sentence,vowels);

        //method called for counting vowels in the sentence
        vowels = countVowels(sentence, vowels); 

        //outputs of numbers of characters,words and vowels
        System.out.println("Characters: "+characters);
        System.out.println("Words: "+words);
        System.out.println("Vowels: "+vowels);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(index=0;index<sentence.length();index++){
            if(sentence.charAt(index)=='a'||sentence.charAt(index)=='e'||sentence.charAt(index)=='i'||sentence.charAt(index)=='o'||sentence.charAt(index)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);

        scanner.close(); // added close method for scanner.best practice

    } // end of main function/method

    
     //method for counting characters
    static int countCharacters(String sentence, int characters){
        
        int index;
        for(index=0;index<sentence.length();index++){
            characters=characters+1;
        }

        return characters;
    }

    //method for counting words
    static int countWords(String sentence,int words){
        int index; 
        if(sentence.length()>0)
            words=1;

        for(index=0;index<sentence.length();index++){
            if(sentence.charAt(index)==' ')
                words=words+1;
        }

        return words;
    }

    //method for counting vowels
    static int countVowels(String sentence,int vowels){

        int index;
        for(index=0;index<sentence.length();index++){

            if(sentence.charAt(index)=='a')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='e')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='i')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='o')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='u')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='A')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='E')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='I')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='O')
                vowels=vowels+1;
            else if(sentence.charAt(index)=='U')
                vowels=vowels+1;
        }

        return vowels;
    }


}


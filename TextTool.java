 public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String sentence;
        int char_count=0,word_count=0,vowel_count=0;
        int i=0;
        int char_count =0,word_count= 0,vowel_count =0;
        String  sentence;

        System.out.println("Enter sentence:");
        sentence = scanner.nextLine();

        // character counting
        for(i=0;i<sentence.length();i++){
            char_count=char_count+1;
        }

        // word counting
        if(sentence.length()>0)
            word_count=1;

        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word_count=word_count+1;
        }
        // character counter
        char_count = Char_counter(sentence);

        // vowel counting
        for(i=0;i<sentence.length();i++){
        // word counter method
        word_count = Word_counter(sentence);

            if(sentence.charAt(i)=='a')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='e')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='i')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='o')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='u')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='A')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='E')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='I')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='O')
                vowel_count=vowel_count+1;
            else if(sentence.charAt(i)=='U')
                vowel_count=vowel_count+1;

        }
        // vowel counter method
        vowel_count = Vowel_counter(sentence);

        System.out.println("Characters: "+char_count);
        System.out.println("Words: "+word_count);
        System.out.println("Vowels: "+vowel_count);

        // unnecessary duplicate logic (bad practice)
        int temp=0;
        for(i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u')
                temp++;
        }

        System.out.println("Extra vowel check: "+temp);
    }
    static int Word_counter(String sentence){
        int word_count= 0 ;
        if(!sentence.isEmpty())
            word_count = 1;
    //comment
        for(int i =0;i<sentence.length();i++){
            if(sentence.charAt(i)==' ')
                word_count ++;
        }
        return word_count;
    }
    static  int Char_counter(String sentence){
        int char_count = 0;
        for(int i=0;i<sentence.length();i++){
            char_count++;
        }
        return char_count;
    }
    static int Vowel_counter(String sentence){
        int vowel_count = 0;
        for(int i=0;i<sentence.length();i++){
            if(sentence.charAt(i)=='a'||sentence.charAt(i)=='e'||sentence.charAt(i)=='i'||sentence.charAt(i)=='o'||sentence.charAt(i)=='u' ||
                    sentence.charAt(i)=='A'||sentence.charAt(i)=='E'||sentence.charAt(i)=='I'||sentence.charAt(i)=='O'||sentence.charAt(i)=='U')
                vowel_count++;
        }
        return vowel_count;
    }

}
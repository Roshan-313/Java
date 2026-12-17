package strings;

public class demo1 
{
    static void countSpecialChar()
    {
        char []ch = {'a','@','3','$','P','#'};
        int SCount = 0;
        for(int i = 0; i < ch.length; i++)
        {
            if(!(ch[i] >= 'A' && ch[i] <= 'Z' || ch[i] >='a' && ch[i] <='z' ||
             ch[i] >='0' && ch[i] <= '9'))
            {
                SCount++;
            }
        } 
        System.out.println(SCount);
    
    }

    static void CountSpecialCharInString()
    {
        String name = "R#G@T$u";

        int count = 0;
        int i = 0;
        while (i < name.length()) 
        {
            char ch = name.charAt(i);
            if(!(ch >= 'A' && ch <= 'Z' || ch >='a' && ch <='z' ||
             ch >='0' && ch <= '9'))
            {
                count++;
            }
            i++;
        }
        System.out.println(count);
    }

    static void countOccurences()
    {
        char[] ch = {'j','a','v','a'};

        char key =  'a';
        int count = 0;
        for(int i = 0 ; i < ch.length; i++)
        {
            if(ch[i] == key)
            {
                count++;
            }
        }
        System.out.println(count);
    }

    static void findLargestChar()
    {
        String name = "Roshan";
        char largest = name.charAt(0);
        int i = 0;
        while (i < name.length()) 
        {
            if(name.charAt(i) > largest)
            {
                largest = name.charAt(i);
            }
            i++;       
        }
        System.out.println(largest);
    }

    static void repalceVowels()
    {
        char[] name = {'p','r','o','g','r','a','m'};
        int i = 0;
        while (i < name.length) 
        {
            char ch = name[i];
            if(ch == 'A' || ch == 'a' || ch == 'E' || ch == 'e' || ch == 'I' || ch =='i' || ch == 'O'
                || ch == 'o' || ch == 'U' || ch == 'u')
                {
                    name[i] = '*';
                }
                i++; 
        }

        for(char  x : name)
        {
            System.out.print(x);
        }
    }

    static void printLengthOfLastWord()
    {
       String s = "Hello World ";
        int count = 0;
       int i = s.length()-1;
       while (i >= 0 && s.charAt(i) == ' ' ) 
       {
            i--;
       }

       while (i >= 0 && s.charAt(i) != ' ') 
       {
            count++;
            i--;
       }
       System.out.println(count);
    }
    
    static void reverseWord()
    {
        //char [] temp = {'L','e','t','\'','s',' ','C','o','d','e',' ','j','a','v','a'};
        String str = "Let's Code Java";
        char[] temp = str.toCharArray();
        int start = 0;

        for(int i = 0; i <= temp.length; i++)
        {
            if(i == temp.length || temp[i] == ' ')
            {
                int left = start; 
                int right = i - 1;//5-1=4

                while (left < right) 
                {
                    char t = temp[left];
                    temp[left] = temp[right];
                    temp[right] = t;
                    left++;
                    right--;
                }

                start = i + 1;
            }   
            
        }

        for(char x : temp)
        {
            System.out.print(x);
        }


    }

    static void maximumWords()
    {
        String[] sentences = {"alice and bob love",
                             "i think so too", 
                             "this is great thanks"};

        int max = 0;

        for(int i = 0; i < sentences.length;i++)
        {
            int words = 1;
            for(int j = 0; j < sentences[i].length();j++)
            {
               if(sentences[i].charAt(j) == ' ')
               {
                    words++;
               }
            }
            if(words > max)
            {
                max = words;
            }
        }
        System.out.println(max);
    }

    static void isCheckPalindrome()
    {
        String s = "A man, a plan, a canal: Panama";
        String result = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        int left = 0;
        int right = result.length()-1;
        while (left < right) 
        {
            if(result.charAt(left) != result.charAt(right))
            {
                System.out.println("false");
            }
            left++;
            right--;
            
        }
        System.out.println(true);
    }

    
    // String in build methods
    //converts string to char array
    // String is immutuable,but char array is mutable 
    //syntax : char[] arr = str.toCharArray();
    static void StringToArray()
    {
        String name = " Algorithm ";
        char [] arr = name.toCharArray();
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }

    }

    // equals()
    // this compare two strings for exact equality
    //actaully this compares content 
    //syntax : str1.equals(str2);
    static void demoEquals()
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));
    }

    //equalsIgnoreCase() -- ignores case sensitive letter
    //compares two strings ignoring case
    //upper case and lower case letters are treated as equal
    //syntax : str1.equalsIgnoreCase(str2)

    static void demoEqualIgnorecase()
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";   

        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str1.equalsIgnoreCase(str3));
    }

    //compareTo()
    //compares two strings lexicographically
    //returns
    //0 --> of String are equal
    //<0 --> First string comes before second string
    //0> --> First comes after second
    //comparision is based on unicode values
    static void demoCompareTo()
    {
        String str1 = "Apple";
        String str2 = "Banana";
        String str3 = "Apple";
        
        System.out.println(str1.compareTo(str2));
        System.out.println(str2.compareTo(str1));
        System.out.println(str1.compareTo(str3));
    }

    static void demoTrim()
    {
        String str = "  Java  ";
        String result = str.trim();
        System.out.println(result);

    }

    static void demoSplit()
    {
        String str = "Ja    va";
        String[] result = str.split(" ");
        for(String x : result)
        {
            System.out.print(x);
        }
    }

    static void demoIsEmpty()
    {
        String str1 = "";
        String str2 = " ";
        String str3 = "Java";

        System.out.println(str1.isEmpty());
        System.out.println(str2.isEmpty());
        System.out.println(str3.isEmpty());

    }

    static void demoSubStringBegin()
    {
        String sentence = "Programming";
        System.out.println(sentence.substring(3));
    }

    static void demoSubStringBeginAndEnd()
    {
        String str = "Algorithm";
        System.out.println(str.substring(0,4));
    }

    static void demoReplace()
    {
        String str = "Java";
        String result = str.replace('J','*');
        System.out.println(result);
    }
    
    static void demoIndexOf()
    {
        String str = "www.google.com";
        System.out.println(str.indexOf("."));
    }

    static void demoLastIndexOf()
    {
        String str = "www.google.com";
        System.out.println(str.indexOf(".", 4));
    }
    public static void main(String[] args)
    {
        // countSpecialChar();
        // CountSpecialCharInString();
        // countOccurences();
        // findLargestChar();
        // repalceVowels();
        // printLengthOfLastWord();
       // reverseWord();
        //maximumWords();
        //isCheckPalindrome();

        // System.out.println();
        // StringToArray();
        // demoEquals();
        // demoEqualIgnorecase();
        // demoCompareTo();

        // demoTrim();
        // demoSplit();
        // demoIsEmpty();
        // demoSubStringBegin();
        // demoSubStringBeginAndEnd();
        // demoReplace();
        // demoIndexOf();
        demoLastIndexOf();
    }
    
}

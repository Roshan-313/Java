package strings;

public class LearnString 
{
    static void demo1()
    {
        System.out.println("Default Values");
        char[] ch = new char[5];
        for(int i = 0; i < ch.length; i++)
        {
            System.out.print((int)(ch[i]) +" ");
        }
        //String result = new String();
    }

    static void demo2()
    {
        System.out.println("Initialisation");
        char[] ch = {'1','a','2','b','3','c'};
        for(int i = 0 ; i < ch.length; i++)
        {
            System.out.print(ch[i] + " ");
        }
    }

    static void getLength()
    {
        System.out.println("Get Length");
        char[] ch = {'1','a','2','b','3','c'};
        System.out.println(ch.length);
    }
     
    static void printChar()
    {
        System.out.println("Print Character");
        char[] arr = {65,66,67,68,69};
        //System.out.println(arr);
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " ");
        }

    }

    static void partialInitilization()
    {
        System.out.println("Partial Initilization");
        char [] arr = new char[5];
        arr[0] = '1';
        arr[1] = '2';
        int i = 0;
        while (i < arr.length) {
            System.out.print(arr[i] + " ");
            i++;
        }
    }

    static void printNameAndLength()
    {
        System.out.println("Print Name And Length");
        String name = "ROSHAN";

        //String name1 = "Shivu";
        System.out.println(name);
        System.out.println(name.length());
        
    }

    static void charConvert()
    {
        System.out.println("Convert Character");
        char ch = 'A';
        System.out.println((char)(ch+1));
    }
    
    static void printPrevChar()
    {
        System.out.println("Previous Character");
        char ch = 'C';
        System.out.println((char)(ch-1));
    }

    static void lowerToUpperCase()
    {
        System.out.println("LowerCase To UpperCase");
        char ch = 'a';
        System.out.println((char)(ch-32));
    }

    static void findUpperCaseOrLowerCase()
    {
        char ch = 'g';
        if(ch >= 'A' && ch <= 'Z')
        {
            System.out.println(ch  +" is UpperCase");
        }
        else
        {
            System.out.println(ch + " is LowerCase");
        }
    }

    static void printEvenIndexChar()
    {
        char[] arr = {'J','A','V','A'};
        int i = 0;
        while(i < arr.length)
        {
            if(i % 2 == 0)
            {
                System.out.print(arr[i] + " ");
            }
            i++;
        }
    }

    static void printEvenIndexCharInString()
    {
        String name = "ROSHAN";
        int i = 0;
        while(i < name.length())
        {
            if(i % 2 == 0)
            {
                System.out.print(name.charAt(i)+ " ");
            }
            i++;
        }
    }

    static void printMiddleChar()
    {
        String name = "ROSHAN";
        
        if(name.length() % 2 == 0)
        {
            System.out.println(name.charAt(name.length()/2 -1) + " "+ name.charAt(name.length()/2));
        }
        else
        {
            System.out.println(name.charAt(name.length()/2));
        }

        char [] arr = {'P','R','I','N','T'};
        if(arr.length % 2 == 0)
        {
            System.out.println(arr[arr.length/2 - 1] + " " + arr[arr.length/2]);
        }
        else
        {
            System.out.println(arr[arr.length/2]);
        }

        
    }


    public static void main(String[] args)
    {
        // demo1();
        // System.out.println();
        // demo2();
        // System.out.println();
        // getLength();
        // System.out.println();
        // printChar();
        // System.out.println();
        // partialInitilization();
        // System.out.println();
        // printNameAndLength();
        // System.out.println();
        charConvert();
        System.out.println();
        printPrevChar();
        System.out.println();
        lowerToUpperCase();
        System.out.println();
        findUpperCaseOrLowerCase();
        System.out.println();
        printEvenIndexChar();
        System.out.println();
        printEvenIndexCharInString();
        System.out.println();
        printMiddleChar();
        
    }
    
}

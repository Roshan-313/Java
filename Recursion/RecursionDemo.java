package Recursion;

public class RecursionDemo
{
    public static void fun(int n)
    {
            if(n>0)
            {
                fun(n-1);//call then print 
                System.out.println(n);
                fun(n-1); // call print 
            }
    }
    public static void main(String[] args)
    {
        fun(3);
    }
    
}

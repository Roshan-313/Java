package JavaAssinmentQuestions.Varargs;

public class Shownames 
{
    static void show(String ... x)
    {
       for(int i = 0; i < x.length; i++)
       {
        System.out.println(x[i]);
       }
    }
    public static void main(String[] args)
    {
        show("Roshan", "Swaroop", "Shivakumar", "Suraj p", "Monish");
    }
    
}

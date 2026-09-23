public class MethodsDemo 
{
    // static void display()
    // {
    //     System.out.println("Hello");

    // }

    // demo of non void returnn type 
    static int max(int x, int y) // x = 10 , y = 20 --> recive data --> formal parameter
    {
        if(x > y)
            return x;
        else
            return y;
        // scope checking 
        //System.out.println(a) a is not in this method
    }
    public static void main(String[] args)
    {
        // display();
        // display();
        int a = 10 , b = 20 ; // parameter passing -- send data --> actual parameters
        int c = max(a, b);
        System.out.println(c);

    }
}

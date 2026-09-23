class Method
{
    // 1. No arguments, No return
    void greet()
    {
        System.out.println("Hi");
    }

    // 2. Arguments, No return
    void printSum(int a, int b)
    {
        System.out.println("sum = " + (a + b));
    }

    // 3. No arguments, Return
    int getnumber()
    {
        return 100;
    }

    // 4. Arguments and Return
    int max(int x, int y)
    {
        if(x > y)
            return x;
        else
            return y;
    }

    public static void main(String[] args)
    {
        // Object for greet
        Method obj1 = new Method();
        obj1.greet();

        // Object for printSum
        Method obj2 = new Method();
        obj2.printSum(10, 20);

        // Object for getnumber
        Method obj3 = new Method();
        int num = obj3.getnumber();
        System.out.println(num);

        // Object for max
        Method obj4 = new Method();
        int maximum = obj4.max(10, 20);
        System.out.println(maximum);
    }
}
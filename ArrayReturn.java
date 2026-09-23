
public class ArrayReturn 
{
    public static void main(String[] args)
    {
        // int[] userInput = {2, 5, 6, 8};
        // int[] evenNUmbers = {0, 0, 0, 0};
        // getEvenNumbers( userInput, evenNUmbers);

        int number = 10;
        makeItHalf(number);
        System.out.println(number);

        int number2 = 20;
        number2 = makeItHalf_v2(number2);
        System.out.println(number2);

        // int num = 30;
        // num = makeItHalf_v1(num);
        // System.out.println(num);

        // user defined datatype
        Data newData = new Data();
        newData.number = 100;

        makeItHalf(newData);
        System.out.println(newData.number);

        int number3 = 60;
        number3 = makeItDouble_v1(number3);
        System.out.println(number3);

        makeItDouble(newData);
        System.out.println(newData.number);





        
    }

    // public static int[] getEvenNumbers(int [] num)
    // {
    //    // int[] ArrayReturn.getEvenNumbers(int[] num);

    // }

    //call by value 
    public static int makeItHalf(int number)
    {
        number = number / 2;
        return number;
        
    }

    // call by value
    public static int makeItHalf_v2(int  number2)
    {
        number2 = number2 / 2;
        return number2;
    }

    //call by refer
    // public static int makeItHalf_v1(int num)
    // {
    //     num = num / 2;
    //     ArrayReturn obj = new ArrayReturn();
    //     num = obj.makeItHalf_v1(num);
    //     return num;

       
    //  }

    public static void makeItHalf(Data myData)
    { 
        myData.number = myData.number/2;
    }

    public static void makeItDouble(Data myData)
    {
        myData.number = myData.number + myData.number;
    }

    public static int makeItDouble_v1(int number3)
    {
        number3 = number3 + number3;
        return number3;
    }

    


    
}

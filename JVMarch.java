public class JVMarch //method area
{
    public static void main(String[] args)
    {
        int x = 10;//-->stack
        int y = 20;//-->stack
        int z = x+y;//-->stack
        String str = new String("Sum:"+z);//-->stack
        System.out.println(str+z);


    }
    
}

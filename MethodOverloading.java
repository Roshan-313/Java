public class MethodOverloading 
{
    int max(int x , int y)
    {
        if(x > y)
        {
            return x;
        }
        else
        {
            return y;
        }
    }
    
    float max(float x , int y)
    {
        if(x > y)
        {
            return x;
        }
        else
        {
            return y;
        }
    }

    int max(int x , int y , int z )
    {
        if(x > y && x > z)
        {
            return x;
        }
        else if( y > x && y > z)
        {
            return y;
        }
        else
        {
            return z;
        }
    }
    
    public static void main(String [] args)
    {
        MethodOverloading obj = new MethodOverloading();
        System.out.println(obj.max(10,20));
        System.out.println(obj.max(10,20,30));
    }
    
}

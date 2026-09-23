package JavaAssinmentQuestions.ForEach;

public class Pnzobj
{
    void pnz(int []arr)
    {
        int p = 0;
        int n = 0;
        int z = 0;
        for(int x : arr)
        {
            if(x > 0)
            {
                p++;
            }
            else if( x == 0)
            {
                z++;
            }
            else
            {
                n++;
            }
        }
        System.out.println("Positive : " +p);
        System.out.println("Negative :" +n);
        System.out.println("Zeros :" +z);
        
    }
    public static void main(String[] args)
    {
        int arr[] = {10, -5, 38, -9, 0, -9, 0 };
        Pnzobj obj = new Pnzobj();
        obj.pnz(arr);
        
    }
    
}

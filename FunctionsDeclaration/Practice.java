package FunctionsDeclaration;

public class Practice 
{
    public static void printLeftToRight(int [] a)
    {
        for(int i = 0; i < a.length; i++)
        {
            System.out.print(a[i] + " ");
        }
    }

    public static void printRightToLeft(int [] a)
    {
        for(int i = a.length-1 ; i >= 0 ; i--)
        {
            System.out.print(a[i] + " ");
        }
    }

    public static void printFromCentreToBothEnds(int [] a)
    {
        int left = 0;
        int right = 0;

        if(a.length % 2 == 0)
        {
            right = a.length / 2;
            left = right - 1;
        }
        else
        {
            right = a.length / 2;
            left = right;
        }

        while (left >= 0 && right < a.length) 
        {
            System.out.print(a[left] + " --> " + a[right]);

            if (left + 1 <= right - 1)
            {
                System.out.print(" --> ");
            }
            left --;
            right ++;
            
        }
    }

    public static void printFromBothSidesToCentre(int [] a)
    {
        int left = 0;
        int right = a.length-1;

        while (left <= right)
        {
            if(left == right)
            {
                System.out.print(a[left]);
            }
            System.out.print(a[left] + " -->" + a[right] );

            if (left + 1 <= right - 1)
            {
                System.out.print(" --> ");
            }
            left ++;
            right --;
            
        }
        
    }
    public static void main(String[] args)
    {
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};


        printLeftToRight(arr);
        System.out.println();
        printRightToLeft(arr);
        System.out.println();
        printFromCentreToBothEnds(arr);
        System.out.println();
        printFromBothSidesToCentre(arr);
    }
    
}

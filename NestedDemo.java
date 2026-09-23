public class NestedDemo 
{
    public static void main(String[] args)
    {
        // for( int i = 1 ; i <= 3 ; i++)
        // {
        //     for( int j = 1 ; j <= 3 ; j++)
        //     {
        //         System.out.print("(" + i + "," + j +")" + ",");
        //     } 
        //     System.out.println();
        // }

        // for(int i = 1 ; i <= 10 ; i++)
        // {
        //     if(i%2 != 0)
        //       // break;
        //     continue;

        //         System.out.println(i);
            
        // }

        // while inside while
        // int i = 1;
        // while (i <= 4) 
        // {
        //     int j = 1;
        //     while (j <= 4) 
        //     {
        //         System.out.print(j+ "  ");
        //         j++;
                
        //     }
        //     System.out.println();
        //     i++;
        // }

        // do while inside do while

        // int i = 1;
        // do
        // {
        //     int j = 1;
        //     do
        //     {
        //         System.out.print(" ROSHAN ");
        //         j++;
        //     }while(j <= 4);
        //     System.out.println();
        //     i++;
        // }while(i <= 3);

        int i = 1;
        while (i <= 3) 
        {
            for(int j = 1 ; j <= 4 ; j++)
            {
                System.out.print(" * ");
            }
            System.out.println();
            i++;
        }

    }
    
}

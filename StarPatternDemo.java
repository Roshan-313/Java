public class StarPatternDemo
{
    public static void main(String[] args)
    {
//         for(int i = 1; i <= 5; i++)
//         {
//         for(int j = 1; j <= 5; j++)
//           {
//         if(i <= 3)
//         {
//             if(j >= 4 - i && j <= 2 + i)
//             {
//                 System.out.print("* ");
//             }
//             else
//             {
//                 System.out.print("  ");
//             }
//         }
//         else
//         {
//             if(j >= i - 2 && j <= 8 - i)
//             {
//                 System.out.print("* ");
//             }
//             else
//             {
//                 System.out.print("  ");
//             }
//         }
//     }


    // System.out.println();
    // }


    //    for( int i = 1 ; i <= 5 ; i++)
    //    {
    //     for( int j = 1 ; j <= 5 ; j++)
    //     {
    //         if( j <= i)
    //         {
    //             System.out.print(" * ");
    //         }
    //         else
    //         {
    //             System.out.print(" ");
    //         }
    //     }
    //     System.out.println();
    //    }


    // for( int i = 1 ; i <= 5 ; i++)
    //    {
    //     for( int j = 1 ; j <= 5 ; j++)
    //     {
    //         if( j <= 6-i)
    //         {
    //             System.out.print(" * ");
    //         }
    //         else
    //         {
    //             System.out.print(" ");
    //         }
    //     }
    //     System.out.println();
    //    }

    // for(int i = 1; i <= 5; i++)
    // {
    //     for(int j = 1; j <= 5; j++)
    //     {
    //          if(j >= i)
    //         {
    //           System.out.print(" * ");
    //         }
    //         else
    //        {
    //           System.out.print("   ");
    //        }
    //     }
    //     System.out.println();
    // }


    // for(int i = 1; i <= 5; i++)
    // {
    //     for(int j = 1; j <= 5; j++)
    //     {
    //          if(j >= 6 - i)
    //         {
    //           System.out.print(" * ");
    //         }
    //         else
    //        {
    //           System.out.print("   ");
    //        }
    //     }
    //     System.out.println();
    //  }

    // for(int i = 1; i <= 4; i++)
    // {
    //     for(int j = 1; j <= 7; j++)
    //     {
    //          if(j >= 5-i && j <= 3+i)
    //         {
    //           System.out.print(" * ");
    //         }
    //         else
    //        {
    //           System.out.print("   ");
    //        }
    //     }
    //     System.out.println();
    // }

    // for(int i = 1; i <= 5; i++)
    // {
    //     for(int j = 1; j <= 9; j++)
    //     {
    //          if(j >= i && j <= 10-i)
    //         {
    //           System.out.print(" * ");
    //         }
    //         else
    //        {
    //           System.out.print("   ");
    //        }
    //     }
    //     System.out.println();
    // }

    // int count = 0;
    // for(int i = 1 ; i <= 5 ; i++)
    // {
    //     for(int j = 1 ; j <= 5 ; j++)
    //     {
    //         count++;
    //         System.out.print(count + " ");
    //         //System.out.format("%02d" + " ", count);
    //     }
    //     System.out.println();
    // }

    // for( int i = 1 ; i <= 5 ; i++)
    // {
    //     for( int j = 1 ; j <= i ; j++)
    //     {
    //         //System.out.print(" * " + " ");
    //         System.out.print( j + " ");
    //     }
    //     System.out.println();
    // }


    // int count = 0;
    // for( int i = 1 ; i <= 5 ; i++)
    // {
    //     for( int j = 1 ; j <= i ; j++)
    //     {
    //         count++;   
    //         System.out.print( count +  " ");
    //     }
    //     System.out.println();
    // }

    // for(int i = 1 ; i <= 5 ; i++)
    // {
    //     for( int j = 1 ; j <= 6 - i ; j++)
    //     {
    //         //System.out.print(j+ " ");
    //         System.out.print(" * ");
    //     }
    //     System.out.println();
    // }

    for( int i = 1 ; i <= 5 ; i++)
    {
        for(int j = 1 ; j <= 5 ; j++)
        {
            if(j >= i )
            {
                System.out.print("* ");
            }
            else
            {
                System.out.print("  ");
            }
        }
        System.out.println();
    }
    }
}
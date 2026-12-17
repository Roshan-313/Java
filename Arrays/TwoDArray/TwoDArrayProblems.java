package Arrays.TwoDArray;


import java.util.Arrays;

public class TwoDArrayProblems
{
    static int getSumOfElements(int[][] A)
    {
        int Sum = 0;

        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                Sum = Sum + A[i][j];
            }
        }
        return Sum;
    }


    static int getMaxElement(int[][] A)
    {
        int Max = A[0][0];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                if(A[i][j] > Max)
                {
                    Max = A[i][j];
                }
            }
        }
        return Max;
    }



    static int getMinElement(int[][] A)
    {
        int Min = A[0][0];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                if(A[i][j] < Min)
                {
                    Min = A[i][j];
                }
            }
        }
        return Min;
    }


    static int[] getEvenAndOddCount(int[][] A)
    {
        int EvenCount = 0;
        int OddCount = 0;
        
        for(int i = 0 ;i < A.length; i++)
        {
            for(int j = 0 ; j < A[i].length; j++)
            {
                if(A[i][j] % 2 == 0)
                {
                    EvenCount++;
                }
                else
                {
                    OddCount++;
                }
            }
        }
        return new int[] {EvenCount,OddCount};
    }


    static boolean searchElement(int[][] A,int key)
    {
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[i].length; j++)
            {
                if(A[i][j] == key)
                {
                    return true;
                }
            }
        }

        return false;

    }


    static int [][] scalarMultiplication(int [][] A, int Scalar)
    {
        int [][] C = new int[A.length][A[0].length];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0 ; j < A[0].length; j++)
            {
                C[i][j] = A[i][j] * Scalar;
            }
        }
        return C;
    }


    static int getEvenElementsSum(int[][] A)
    {
        int evenSum = 0;
        for(int i = 0 ; i < A.length; i++)
        {
            for(int j = 0 ; j < A[i].length; j++)
            {
                if(A[i][j] % 2 == 0)
                {
                    evenSum = evenSum + A[i][j];
                }
            }
        }
        return evenSum;
    }
                

    static int [][] getSumOfEachRow(int[][] A)
    {
        int[][] C = new int[A.length][1];
        for(int i = 0; i < A.length; i++)
        {
            int RowSum = 0;
            for(int j = 0; j < A.length; j++)
            {
                RowSum = RowSum + A[i][j];
            }
            C[i][0] = RowSum; 
        }
        return C;
    }


    static int [][] getSumOfEachColumn(int[][] A)
    {
        int [][] C = new  int[1][A.length];
        for(int j = 0 ; j < A[0].length; j++)
        {
            int ColSum = 0;
            for(int i = 0; i < A.length; i++ )
            {
                if(j < A[i].length)
                {
                    ColSum = ColSum + A[i][j];
                }
            }
            C[0][j] = ColSum;
        }
        return C;
    }


    static int getSumOfElementsGreaterThan50(int[][] A)
    {
        int Sum = 0 ;
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0 ; j < A[0].length; j++)
            {
                if(A[i][j] > 50)
                {
                    Sum = Sum + A[i][j];
                }
            }
        }
        return Sum;
    }

    
    static int[][] getMaxInEveryRow(int[][] A)
    {
        int[][] C = new int[A.length][A[0].length];
        for(int i = 0 ; i < A.length; i++)
        {
            int max = A[i][0];
            int index = 0;
            for(int j = 1  ; j < A[0].length; j++)
            {
                if(A[i][j] > max)
                {
                    max = A[i][j];
                    index = j;
                }
               // C[i][0] = max;
            }
            C[i][index] = max;
        }
        return C;
    }


    static int[][] getMinInEveryRow(int[][] A)
    {
        int [][] C = new int[A.length][1];
        for(int i = 0 ; i < A.length; i++)
        {
            int Min = A[i][0];
            for(int j = 0 ; j < A[0].length; j++)
            {
                if(A[i][j] < Min )
                {
                    Min = A[i][j];
                }
            }
            C[i][0] = Min; 
        }
        return C;
    }


    static int[][] multiplyMatrixByNegativeOne(int[][] A)
    {
        int[][] C = new int[A.length][A[0].length];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0 ; j < A.length; j++)
            {
                C[i][j] = A[i][j] * -1;
            }
        }
        return C;
    }


    static int[][] multiplyMainDiagonalByTen(int[][] A)
    {
        int [][] C = new int[A.length][A[0].length];
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[0].length; j++)
            {
                if(i == j)
                {
                    C[i][j] = A[i][j] * 10;
                }
                else
                {
                    C[i][j] = A[i][j];
                }
            }
        }
        return C;
    }


    static int getCountOfMainDiagonal(int[][] A,int num)
    {
        int count = 0; 
        for(int i = 0 ; i < A.length; i++)
        {
            for(int j = 0; j < A[0].length; j++)
            {
                if(i == j)
                {
                    if(A[i][j] == num)
                    {
                        count++;
                    }
                }
            }
        }
        return count;
    }


    static boolean isElementPresent(int[][] A, int element)
    {
        for(int i = 0; i < A.length; i++)
        {
            for(int j = 0; j < A[0].length; j++)
            {
                if(i == j)
                {
                    if(A[i][j] == element)
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    

    // LeetCode : 1572

    static int getDiagonalSum(int[][] A) 
    {
        int sum = 0;
        for(int i = 0; i < A.length; i++)
        {
            sum += A[i][i];
            sum += A[i][A.length-i-1];
        }

        if(A.length % 2 != 0 )
        {
            sum -= A[A.length/2][A.length/2];
        }
        return sum;
    }


    static int[][] tranposeMatrix(int[][] matrix) 
    {
       int[][] result = new int[matrix[0].length][matrix.length];
       for(int i = 0; i < matrix.length; i++)
       {
            for(int j = 0; j < matrix[i].length; j++)
            {
                result[j][i] = matrix[i][j];
            }
       } 
       return result;
    }
    public static void main(String[] args)
    {
        int[][] A = {
            {3,5,9},
            {7,6,2},
            {4,8,1}
        };

        int[][] B = {
            {10,20,30},
            {60,10,80},
            {55,44,33}
        };

        //Sum of all elements in 2D Array
        int sum = getSumOfElements(A);
        System.out.println("Sum = "+ sum);

        //Find Maximum Element in 2D Array
        int max = getMaxElement(A);
        System.out.println("Max = "+max);

        //Find Minimum Element in 2d Array
        int min = getMinElement(A);
        System.out.println("Min = " + min);

        //return Even And Odd Count
        int [] result = getEvenAndOddCount(A);
        System.out.println(Arrays.toString(result));

        //Search Element
        int key = 9;
        boolean result1 = searchElement(A,key);
        if(result1 == true)
        {
            System.out.println("Key is found");
        }
        else
        {
            System.out.println("key is not found");
        }


        //Scalar Multiplication
        int Scalar = 2;
        int[][]  result2 = scalarMultiplication(A, Scalar); 
        System.out.println("Scalar Multiplication : ");
        for(int[] x : result2)
        {
            for(int y : x)
            {
                System.out.print(y + "  ");
            }
            System.out.println();
        }


        //Problem - 1 : Sum Of all even elements in 2D array
        int EvenSum = getEvenElementsSum(A);
        System.out.println("Even Elements Sum = " + EvenSum);

        //Problem - 2 : Sum of Each Row Elements
        int[][] RowSum  = getSumOfEachRow(A);
        System.out.println("Sum Of Elements in Each Row");
        for(int[] x : RowSum)
        {
            for(int y : x)
            {
                System.out.print(y + " ");
            }
            System.out.println();
        }

        //Problem - 3 : Sum of Elements In Each Column
        int [][]  ColSum = getSumOfEachColumn(A);
        System.out.println("Sum of Elements In Each Column");
        System.out.print("[");
        for(int [] x : ColSum)
        {
            for(int y : x)
            {
                System.out.print(y +" ");
            }
        }
        System.out.print("]");
        System.out.println();


        //Problem - 4 : Sum Of elements greater than 50
        int Sum = getSumOfElementsGreaterThan50(B);
        System.out.println("Sum Of Elements greater than 50 ");
        System.out.println(Sum);
        System.out.println();

        // Problem - 5 : Find Maximum element in 2D array
        int [][] MaxElementInRow = getMaxInEveryRow(A);
        System.out.println("Printing Maximum Element in a Row");
        for(int[] x : MaxElementInRow)
        {
            for(int y : x)
            {
                System.out.print(y + " ");
            }
            System.out.println();
        }

        //Problem - 6 : Find Minimum present in each row
        int [][] MinElementInRow = getMinInEveryRow(B);
        System.out.println("Printing Minimum Element in a Row");
        for(int[] x : MinElementInRow)
        {
            for(int y : x)
            {
                System.out.println(y);
            }
        }
        System.out.println();


        //Problem - 7 : Multiply Matrix by -1

        int [][] result3 = multiplyMatrixByNegativeOne(A);
        System.out.println("Multiply Matrix by -1 ");
        for(int [] x : result3)
        {
            for(int y : x)
            {
                System.out.print(y + " ");
            }
            System.out.println();
        }
        System.out.println();

        // Problem - 8 : Multiply main diagonal by 10

        int[][] result4 = multiplyMainDiagonalByTen(A);
        System.out.println("After Multiplying main diagonal by 10");
        for(int[] x : result4)
        {
            for(int y : x)
            {
                System.out.print(y + " ");
            }
            System.out.println();
        }
        System.out.println();

        //Problem - 9 : Count How many times an element occurs
        int num = 10;
        int count = getCountOfMainDiagonal(B, num);
        System.out.println(count);

        //Problem - 10 : search element in main diagonal
        int element = 10;
        System.out.println("the element "+ num + " is ");
        boolean result5 = isElementPresent(B,element);
        if(result5 == true)
        {
            System.out.println("present");
        }
        else
        {
            System.out.println("not present ");
        }
        
        System.out.println();

        // LeetCode : 1572 - diagoanl sum
        
        int diagoanlSum = getDiagonalSum(A);
        System.out.println("Diagonal Sum = " + diagoanlSum);
        System.out.println();

        // LeetCode : 867 - Tranpose Matrix

        int [][] matrix = tranposeMatrix(A);
        System.out.println("Transpose Matrix :");
        for(int[] x : matrix )
        {
            for(int y : x)
            {
                System.out.print(y + " ");
            }
            System.out.println();
        }
    




    }
    
}

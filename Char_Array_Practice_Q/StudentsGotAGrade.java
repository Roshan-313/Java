package Char_Array_Practice_Q;

public class StudentsGotAGrade 
{
    public int getStudentCountofAGrade(char[] arr)
    {
        int count = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 'A')
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        char [] arr = {'A','B','A','C','A','B'};
        StudentsGotAGrade obj = new StudentsGotAGrade();
        int result = obj.getStudentCountofAGrade(arr);
        System.out.println(result);
    }
    
}

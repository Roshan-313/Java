package Integer_Array_Practice_Q;

public class StudentPassedExam 
{
    public int countPassedStudent(int[] arr)
    {
        int count = 0;
        if(arr == null || arr.length == 0)
        {
            return 0;
        }
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] >= 35)
            {
                count++;
            }
        }
        return count;
    }
    public static  void main(String[] args)
    {
        int arr[] = {40, 22, 35, 90, 18};
        StudentPassedExam obj = new StudentPassedExam();
        int result = obj.countPassedStudent(arr);
        System.out.println(result);
    }
    
}

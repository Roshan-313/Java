package Integer_Array_Practice_Q;

public class AverageNumber 
{
    public double getAverage(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0.0;
        }

        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        return (double) sum / arr.length; 
    }

    public static void main(String[] args) {
        AverageNumber obj = new AverageNumber();
        int[] arr = {70, 85, 90, 55};
        double result = obj.getAverage(arr);
        System.out.println("Average : " + result);
    }
}

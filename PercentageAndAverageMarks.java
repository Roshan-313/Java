public class PercentageAndAverageMarks 
{
    public static void main(String[] args)
    {
        int Subject1 = 90;
        int subject2 = 80; 
        int subject3 = 85;
        int subject4 = 75;
        int subject5 = 65;
        int subject6 = 70;
        int total = Subject1 + subject2 + subject3 + subject4 + subject5 + subject6;
        double average = total / 6.0;
        double percentage = (total / 600.0) * 100;
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Percentage: " + percentage + "%");
    }
    
}


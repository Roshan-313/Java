public class SecondToTime 
{
    public static void main(String[] args) {
        int total_seconds = 3600; 
        int hours = total_seconds/3600;  //3600/3600 = 1 hour
        int minutes = (total_seconds%3600)/60; //3600%3600 = 0/60 = 0 minutes
        int seconds = total_seconds%60;// 3600%60 = 0 seconds
        System.out.println("Time is: "+hours+" hour "+minutes+" minutes "+seconds+" seconds");
    }
    
}

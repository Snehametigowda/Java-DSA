package ArrayPractice;

public class MarksOfStudent 
{
    public double averageMarks(int[] arr)
    {
        int sum = 0;
        int totalnum = arr.length;

        for(int i = 0; i < arr.length; i++)
        {
            sum = sum + arr[i];    // sum of all marks
        }

        // average
        double average = sum / totalnum;
        return average;
        

    }
    public static void main(String[] args) 
    {
       int arr[] = {70, 85, 90, 55};

       MarksOfStudent obj = new MarksOfStudent();
       double res = obj.averageMarks(arr);
       System.out.println(res);
    }
}

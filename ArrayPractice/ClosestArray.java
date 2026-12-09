package ArrayPractice;

public class ClosestArray 
{
    public double avgArray(int[] arr)
    {
        int sum = 0;
        int total = arr.length;
        double avg;
        for(int i = 0; i < arr.length; i++)
        {
          sum = sum + arr[i];
        }
        avg = sum / total;

        return avg;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {2, 9, 4, 15};
        ClosestArray obj = new ClosestArray();
        double res = obj.avgArray(arr);
        System.out.println(res);
    }
}

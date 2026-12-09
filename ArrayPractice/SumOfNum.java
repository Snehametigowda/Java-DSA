package ArrayPractice;

public class SumOfNum 
{
    public int sumNumWidPosition(int[] arr)
    {
        int sum = 0;
        for(int i = 0; i < arr.length; i+= 2)
        {
            sum += arr[i];
        }

        return sum;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {10, 3, 20, 7, 30};
        SumOfNum obj = new SumOfNum();
        int res = obj.sumNumWidPosition(arr);
        System.out.println(res);
    }
}

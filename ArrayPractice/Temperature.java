package ArrayPractice;

public class Temperature 
{
    public int hotdays(int[] arr)
    {
        int count = 0;
        for(int i = 0; i < arr.length-1; i++)
        {
            if(arr[i+1] > arr[i] )
            {
                count++;
            }
        }
        return count;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {30, 32, 31, 35, 36, 34, 37};

        Temperature obj = new Temperature();
        int res = obj.hotdays(arr);
        System.out.println(res);
    }
}

package ArrayPractice;
import java.util.*;

public class ReplaceNegToZero 
{
    public int[] negToZero(int[] arr)
    {
    
        for (int i = 0; i < arr.length; i++) 
        {
            if(arr[i] < 0)
            {
                arr[i] = 0;
            }     
        }
        return arr;
    }
    

    public static void main(String[] args) 
    {
       int[] arr = {5, -3, 8, -1, 0};

       ReplaceNegToZero obj = new ReplaceNegToZero();
       int[] res = obj.negToZero(arr);
       System.out.println(Arrays.toString(res));
    }
}

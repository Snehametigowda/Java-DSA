package ArrayPractice;
import java.util.*;
public class SumOfDigits 
{
    public int[] sumOfDigits(int[] arr)
    {
        int[] res = new int[arr.length];
        int j = 0;
        for (int num : arr) 
        {
            int sum = 0;
            int no = num;
            while (no != 0) 
            {
                int rem = no % 10;
                sum = sum + rem;
                no = no/10;
            }
            res[j] = sum;
            j++;
        }

        return res;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {123, 45, 9};
        SumOfDigits obj = new SumOfDigits();
        int[] res = obj.sumOfDigits(arr);
        System.out.println(Arrays.toString(res));
    }
}

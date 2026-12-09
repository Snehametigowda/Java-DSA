
package ArrayPractice;

import java.util.Arrays;

public class CountOddEven 
{
    public int[] countEvenOddNum(int[] arr)
    {
        int countOdd = 0;
        int countEven = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 0)  // even
            {
                countEven++;
            }
            else                 // odd
            {
                countOdd++;
            }
        }
        int[] result = new int[2];
        result[0] = countOdd;
        result[1] = countEven;

        return result;

    }
    
    public static void main(String[] args) 
    {
        int[] arr = {3, 8, 5, 12, 7};
        CountOddEven obj = new CountOddEven();
        int[] res = obj.countEvenOddNum(arr);

        System.out.println(Arrays.toString(res));
    }
}

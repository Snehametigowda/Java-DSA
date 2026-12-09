package ArrayPractice;

import java.util.Arrays;

public class PrintEvenHalfOddDouble 
{
    public int[] printEvenOdd(int[] arr)
    {
       
        int[] res = new int[arr.length];
        
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 0)
            {
                res[i] = arr[i] / 2;
            }
            else
            {
                res[i] = arr[i] * 2 ;
            }
        }       
        return res;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {4, 7, 10, 3};
        PrintEvenHalfOddDouble obj = new PrintEvenHalfOddDouble();
        int[] res = obj.printEvenOdd(arr);
        System.out.println(Arrays.toString(res));
    }
}

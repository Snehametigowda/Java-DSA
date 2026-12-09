package ArrayPractice;

import java.util.Arrays;

public class PrintNumbers 
{
    public int[] printNum(int[] arr)
    {
        int count = 0;

         //loop for counting
        for(int i = 0; i < arr.length; i++)
        {
          if( arr[i] > 50 && arr[i] < 100)
           {
             count++;
           }     
        }
        //create an array for exact size
        int[] res = new int[count];
        int j = 0;

        //to store elements(50 < arr < 100)
        for(int i = 0; i < arr.length; i++)
        {
            if( arr[i] > 50 && arr[i] < 100)
           {
             res[j] = arr[i];
             j++;
           }     
        }
         return res;
    }
    

    public static void main(String[] args) 
    {
        int[] arr = {45, 67, 100, 52, 99, 120, 50};

        //store and print
        PrintNumbers obj = new PrintNumbers();
        int[] res = obj.printNum(arr);
        System.out.println(Arrays.toString(res));
    }
}

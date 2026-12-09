package ArrayPractice;
import java.util.*;

public class StepsCount 
{
    public int[] retunCountBest(int[] arr)
    {
        int count = 0;
        int best = arr[0];
        for(int i = 0; i < arr.length; i++)
        {
            // count
            if(arr[i] > 10000)
            {
                count++;
            }

            // best
            if(arr[i] > best)
            {
                best = arr[i];
            }
        }
        int[] result = new int[2];
        result[0] = count;
        result[1] = best;

        return result;

    }

    public static void main(String[] args) 
    {
        int[] arr = {8000, 12000, 10500, 9000, 15000};

        StepsCount obj = new StepsCount();
        int[] res = obj.retunCountBest(arr);

        System.out.println(Arrays.toString(res));
    }
}

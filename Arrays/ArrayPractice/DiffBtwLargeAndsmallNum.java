package ArrayPractice;

public class DiffBtwLargeAndsmallNum 
{
    public int diffenence(int[] arr)
    {
        int small = arr[0];
        int large = arr[0];
        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > large)
            {
                large = arr[i];
            }
            if(arr[i] < small)
            {
                small = arr[i];
            }
        }
        int differ = large - small;

        return differ;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {14, 3, 27, 9};
        DiffBtwLargeAndsmallNum obj = new DiffBtwLargeAndsmallNum();
        int res = obj.diffenence(arr);
        System.out.println(res);
    }
}

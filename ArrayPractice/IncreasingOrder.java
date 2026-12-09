package ArrayPractice;

public class IncreasingOrder 
{
    public boolean isIncreasing(int[] arr)
    {
        boolean flag = true;
        for (int i = 0; i < arr.length-1; i++) 
        {
            if(arr[i+1] <= arr[i])
            {
                flag = false;
            }
           
        }          
        return flag;
    }
    

    public static void main(String[] args) 
    {
        int[] arr = {2, 5, 9, 14};

        IncreasingOrder obj = new IncreasingOrder();
        boolean res = obj.isIncreasing(arr);

        System.out.println(res);
    }
}

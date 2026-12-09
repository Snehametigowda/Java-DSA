package ArrayPractice;

public class SumFirstAndLast 
{
    public int sum(int[] arr)
    {
        int sum = arr[0] + arr[arr.length-1];

        return sum;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {7, 3, 9, 4};
        SumFirstAndLast obj = new SumFirstAndLast();
        int res = obj.sum(arr);
        System.out.println(res);

    }
}

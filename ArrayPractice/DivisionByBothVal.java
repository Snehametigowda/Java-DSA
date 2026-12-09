package ArrayPractice;

public class DivisionByBothVal 
{
    public int divisionBy3And5(int[] arr)
    {
        int count = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 3 == 0 && arr[i] % 5 == 0)
            {
                count++;
            }
        }
        return count;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {15, 9, 30, 10, 45, 7};

        DivisionByBothVal obj = new DivisionByBothVal();
        int res = obj.divisionBy3And5(arr);
        System.out.println(res);
    }
}

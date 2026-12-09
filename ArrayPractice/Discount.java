package ArrayPractice;

public class Discount 
{
    public int disco(int[] arr)
    {
        int sum = 0;
        int discount = 0;
        for (int i = 0; i < arr.length; i++) 
        {
            sum += arr[i];
        }

        if(sum > 1000)
        {
           discount = (sum * 10)/100;
        }

        int total = sum - discount;
        return total;
    }
    public static void main(String[] args) 
    {
        int[] arr ={400, 350, 450};
        Discount obj = new Discount();
        int res = obj.disco(arr);

        System.out.println(res);
        
    }
}

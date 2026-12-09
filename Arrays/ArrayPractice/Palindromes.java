package ArrayPractice;

public class Palindromes 
{
    
    public  int palindromeCount(int[] arr)
    {
        int count = 0;
    
        for (int num : arr) 
        {
            int digit = 0;
            int no = num;
            while (no != 0) 
            {
                int rem = no % 10;
                digit = (digit * 10) + rem;
                no = no / 10;   
            }

            if(digit == num)
            {
                count++;
            }
        }   
        return count;
    }
    

    public static void main(String[] args) 
    {
        int[] arr = {121, 45, 7, 1331, 80};
        Palindromes obj = new Palindromes();
        int res = obj.palindromeCount(arr);
        System.out.println(res);
    }
}

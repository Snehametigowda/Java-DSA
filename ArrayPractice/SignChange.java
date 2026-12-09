package ArrayPractice;

public class SignChange 
{
    public int signChangesPosToNeg(int[] arr)
    {
        int count = 0;
        for(int i = 0; i < arr.length-1; i++)
        {
            if(arr[i] > 0 && arr[i+1] < 0 || arr[i] < 0 && arr[i+1] > 0)
            {
                count++;
            }
        }
        return count;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {3, -2, -5, 4, 6, -1};
        SignChange obj = new SignChange();
        int res = obj.signChangesPosToNeg(arr);
        System.out.println(res);
    }
}

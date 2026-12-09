package ArrayPractice;

public class CricketMatch 
{
   
    public int overNum(int[] arr)
    {
        int score = arr[0];
        int overnum = 1;
       
        for (int i = 1; i < arr.length; i++) 
        {   
            if(arr[i] > score)
            {
                score = arr[i];
                overnum = i+1;
            }
        }
        return overnum;
    }
    public static void main(String[] args) 
    {
        int[] arr = {6, 12, 4, 15, 9};
        CricketMatch obj = new CricketMatch();
        int res = obj.overNum(arr);
        System.out.println(res);
    }
}

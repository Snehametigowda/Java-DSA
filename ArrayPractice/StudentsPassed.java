package ArrayPractice;

public class StudentsPassed 
{
    public int pass(int[] arr)
    {
        int count = 0;
        for(int i = 0 ; i < arr.length; i++)
        {
            if(arr[i] >= 35)
            {
                count++;
            }
        }
        return count;
    }
    
    public static void main(String[] args) 
    {
        int[] arr = {40, 22, 35, 90, 18};
        StudentsPassed obj = new StudentsPassed();
        int res = obj.pass(arr);
        System.out.println(res);
    }
}

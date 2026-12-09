
public class SecondLargestNum {
    
    public int secondLargest(int[] arr)
    {
        int firstLarg = arr[0];
        int secondLarg = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > firstLarg)
            {
                firstLarg = arr[i];
            }

            if(arr[i] > secondLarg && arr[i] != firstLarg)
            {
                secondLarg = arr[i];
            }
        }
        return secondLarg;

    }

    public static void main(String[] args) 
    {
       // int[] a = {0, -1, -6, -5, -4};    //0
        // int[] a = {-9, -1, -6, -5, -4};   // -1
        // int[] a = {0, 0, 0, 0, 0};      //0
        // int[] a = {1, 2, 2, 3, 3};       // 3
        int[] a = {9, 7, 6, 5, 2, 3, 1};

        SecondLargestNum larg = new SecondLargestNum();

        int res = larg.secondLargest(a);
        System.out.println(res);
    }
}

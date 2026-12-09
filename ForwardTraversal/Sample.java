package ForwardTraversal;

class Sample 
{
    public static void insertionSort(int[] nums)
    {
        if(nums == null || nums.length == 0)
        {
            return;
        }
        for (int i = 1; i < nums.length; i++) 
        {
            int key = nums[i];
            for (int j = i-1; j >= 0; j--) 
            {
                if(nums[j] > key)   
                {
                    nums[j+1] = nums[j];
                }
                else
                {
                    break;
                }
                nums[j] = key;
            }
            System.out.print("pass "+ i + ": ");
            printArray(nums);
        }
    }
    public static void printArray(int[] nums)
    {
        if(nums == null)
        {
            return ;
        }
        for (int i = 0; i < nums.length; i++) 
        {
            System.out.print(nums[i]+" ");
            
        }
        System.out.println();

    }

    public static void main(String[] args) 
    {
        // int[] nums = {90,20,50,40,30};
        // int[] nums = {};
        // int[] nums = null;
        // int[] nums = {-90,-20,-50,-40,-30};
        int[] nums = {5, 4, 3};
        System.out.println("before sorting");
        printArray(nums);
        
        insertionSort(nums);
        System.out.println("After Sorting");
        printArray(nums);
    }
    
}
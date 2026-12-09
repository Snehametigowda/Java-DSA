

public class ArrayProblems
{
    public static  void  printArray(int[] nums)
    {
         if(nums == null)
        {
            return ;
        }

       for (int i = 0; i < nums.length; i++) 
       {
         System.out.println(nums[i]);
       }
    }
    public void remDuplicateUpdateInplaceArray(int[] nums)
    {
        if (nums == null || nums.length == 0)
        {
            return ;
        }

        int readIndex = 1;
        int writeIndex = 0;

        for (    ; readIndex < nums.length; readIndex++) 
        {
            if(nums[readIndex] == nums[readIndex-1])
            {
                continue;
            } 
            else
            {
                nums[writeIndex] = nums[readIndex-1];
                writeIndex++;
            }   
        }
        // //first element
        //  if(writeIndex == 0)
        // {
        //     nums[writeIndex] = nums[0];
        // } 

        //last element
        nums[writeIndex] = nums[nums.length-1];
        writeIndex++;
        
        while (writeIndex < nums.length) 
        {
            nums[writeIndex] = 0;
            writeIndex++;
        }

       
    }


    //write a function to finds the sum of numbers ending with 4
    public int sumOfNumbersEndingWithDigit(int[] nums, int digit)
    {
        if(nums == null || nums.length == 0)
        {
            return -1;
        }
        int sum = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] % 10 == digit)
            {    
            sum = sum + nums[i];
            }
        }
        return sum;
    }
    public static void main(String[] args) 
    {
        ArrayProblems obj = new ArrayProblems();
        // int[] nums = {4, 5, 6, 7, 8, 9, 14, 24};
        // int[] nums = {};
        int[] nums = null;
        int digit = 4;
        // int res = obj.sumOfNumbersEndingWithDigit(nums, digit);
        // System.out.println(res);
        // // int nums1[] = { 1, 1, 2, 3, 4, 4,5};
        // int nums1[] ={1,2};
        // int[] nums1 = {0,0,0,0,0};
        // int nums1[] = {};
        // int[] nums1 = null;
        // int[] nums1 = {1, 1, 1, 1};
        // int[] nums1 ={1, 2, 3, 4, 5};
        // int[] nums1 = {1, 1, 2, 2, 3, 3};
        // int[] nums1 = {-5, -5, -2, 0, 0, 3};
        // int[] nums1 = {5};
        int[] nums1 = {1,2,2,4,5,6,6,8,9};
        obj.remDuplicateUpdateInplaceArray(nums1);
        printArray(nums1);
    }

}
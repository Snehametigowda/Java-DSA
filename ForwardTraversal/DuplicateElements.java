package ForwardTraversal;

import java.util.Arrays;

public class DuplicateElements 
{
    // remove duplicate only print unique elements
    public static int[] removeDuplicateEle(int[] nums)
    {
        int readIndex;
        int count =1;
        for(readIndex = 1; readIndex < nums.length; readIndex++)
        {
            if(nums[readIndex] == nums[readIndex-1])
            {
               continue; 
            }
            count++;
        }
        int write= 0;
        for (int i = 1; i < nums.length; i++) 
        {
            if(nums[i] == nums[i-1])
            {
                continue;
            }
            else 
            {
                nums[write] = nums[i-1];
                write++;
            }
        }
        nums[write] = nums[nums.length-1];
        write++;

         int[] temp = new int[count];
         for (int i = 0, k = 0; i < temp.length; i++,k++) 
         {
            temp[k] = nums[i];
         }
         return  temp;
    
    }
    

    
    public static void main(String[] args) 
    {
        int[] nums = {1,2,2,3,3,3};
        int[] res = removeDuplicateEle(nums);
        System.out.println(Arrays.toString(res));
        
    }
}

package ForwardTraversal;

import java.util.Arrays;

public class ForwardTraversal 
{
    //Count Zeroes
    public int countzeroes(int[] nums)
    {
        int count = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] == 0)
            {
                count++;
            }
        }
        return count;
    }

    //Find max
    public int printMax(int[] nums)
    {
        int max = nums[0];
        for(int i = 1; i < nums.length; i++)
        {
            if(nums[i] > max)
            {
                max = nums[i];
            }
        }
        return max;
    }
    //Find min
    public int printMin(int[] nums)
    {
        int min = nums[0];
        for (int i = 0; i < nums.length; i++) 
        {
            if(nums[i] < min)
            {
                min = nums[i];
            }
        }
        return min;
    }
    //Count negative numbers
    public int countNegNUm(int[] nums)
    {
        int count = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] < 0)
            {
                count++;
            }
        }
        return count;
    }

    //------------------------leetcode problems---------------------------//
   
    //build Array --> 1920
    public int[] buildArray(int[] nums)
    {
        
        int[] ans = new int[nums.length];
       
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] >= 0)
            {
                ans[i] = nums[nums[i]];
            }
            else
            {
                ans[i] = -1;
            }
            
        }

        return ans;
    }

    //Running sum of 1D array --> 1480
    public int[] runningSum(int[] nums) 
    {
        int[] runningSum = new int[nums.length];
        int sum = 0;
        for(int i = 0; i < nums.length; i++)
        {
           sum = sum + nums[i];

           runningSum[i] = sum;
        }
        return runningSum;     
    }

    //Concatenation Array --> 1929
    public int[] getConcatenation(int[] nums) 
    {
        int n = nums.length;
        int[] ans = new int[2*n];
        for(int i = 0 ; i < n; i++)
        {
            ans[i] = nums[i];
            ans[i+n] = nums[i];
        }
        return ans;
    }

    //Smaller number than current --> 1365
    public int[] smallerNumbersThanCurrent(int[] nums) 
    {
        int[] ans = new int[nums.length];
        for(int i = 0; i < nums.length; i++)
        {
            int count = 0;
            for(int j = 0; j < nums.length; j++)
            {
                if(nums[i] > nums[j])
                {
                    count++;
                }  
            }
            ans[i] = count;  
        }
        return ans;
    }
    

    public static void main(String[] args) 
    {
        int[] nums = {1, 0, 0, -4, 6, 0, -7, 2};
        int[] nums1 = {5, 3, 4, 0, 1, 2};
        ForwardTraversal obj = new ForwardTraversal();
        int res = obj.countzeroes(nums);
        System.out.println("Zeroes count = " + res);

        int res1 = obj.printMax(nums);
        System.out.println("Max value = " + res1);

        int res2 = obj.printMin(nums);
        System.out.println("Min value = " + res2);

        int res3 = obj.countNegNUm(nums);
        System.out.println("Negative numbers count = " + res3);

        System.out.println(Arrays.toString(nums1));
        int[] res4 = obj.buildArray(nums1);
        System.out.println("Build Array = " + Arrays.toString(res4));

        int[] res5 = obj.runningSum(nums1);
        System.out.println("Running sum of 1D array = " + Arrays.toString(res5));

        int[] res6 = obj.getConcatenation(nums1);
        System.out.println("Concatenation of Array = " + Arrays.toString(res6));

        int[] res7 = obj.smallerNumbersThanCurrent(nums1);
        System.out.println("Smaller number than current = "+ Arrays.toString(res7));


    }
}
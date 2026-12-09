package ArrayPractice.ArraysPrograms;

import java.util.*;

public class TwoPointers 
{
    // from ends to center
    void printElements(int[] nums)
    {
        int left = 0;
        int right = nums.length-1;

        while (left <= right) 
        {
            if(left == right)
            {
                System.out.println("left "+ nums[left]);
            }
            else
            {
                System.out.println("left "+ nums[left]+ " -> "+"right " +nums[right]);
            }
            left++;
            right--;


        }

    }

    // 
    void printStartFromCenterAndMoveTowards(int[] nums)
    {
        int left;
        int right;

        // even length Array
        if(nums.length % 2 == 0)
        {
            left = nums.length/2 -1; //
            right = nums.length/2;

        }

        // odd length Array
        else
        {
            left = nums.length/2;
            right = left;
        }

        while (left >= 0 && right < nums.length) 
        {
            if(left == right)  // avoid repeat printing
            {
                System.out.println(nums[left]);
            }
            else
            {
                System.out.println(nums[left]  + " --> "+ nums[right]); // print both sides
            }
            left--;
            right++;
        }
    }

    //Revese print using two pointers
    void printReverse(int[] nums)
    {
        System.out.println("reverse elements");
        int left = 0;
        int right = nums.length-1;
       
        while (left <= right)
        {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            
            left++;
            right--;
        }
        System.out.println(Arrays.toString(nums));
        
    }

    //print only first and last elements using two pointers
    void printOnlyFstAndLstElements(int[] nums)
    {
        System.out.println("Fst And Lst Elements");
        if(nums.length < 2)
        {
            return ;
        }

        int left = 0;
        int right = nums.length-1;
       
        System.out.println(nums[left]);

        if(left != right)
        {
            System.out.println(nums[right]);
        }
    }
    //print only sec and sec-last elements using two pointers
    void printOnlySecAndSecLstElements(int[] nums)
    {
        System.out.println("sec and sec-last elements");
        if(nums.length < 2)
        {
            return ;
        }

        int left = 1;
        int right = nums.length-2;
       
        System.out.println(nums[left]);

        if(left != right)
        {
            System.out.println(nums[right]);
        }

    }

    //swap first half and second half
    void swapFistHalfAndSecHalf(int[] nums)
    {
        System.out.println("swap Fist-Half And Sec-Half");
        int first = 0;
        int half = nums.length/2 ;
        int second = half;

        if(nums.length % 2 != 0)
        {
            second++;
        }
        while (first < half && second < nums.length) 
        {
            int temp = nums[first];
            nums[first] = nums[second];
            nums[second] = temp;
            first++;
            second++;
        }
         System.out.println(Arrays.toString(nums));
       

    }
    
    public static void main(String[] args) 
    {
        TwoPointers obj = new TwoPointers();
        int[] nums = {1, 2, 3, 4, 5, 6,7};
        obj.printElements(nums);
        obj.printStartFromCenterAndMoveTowards(nums);
        obj.printReverse(nums);
        obj.printOnlyFstAndLstElements(nums);
        obj.printOnlySecAndSecLstElements(nums);
        obj.swapFistHalfAndSecHalf(nums);

        
    }
}

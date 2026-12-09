package ForwardTraversal;

public class ExamplesOfLeetCode 
{
    public static int getIndex(int[] nums, int target)
    {
    //     for (int i = 0; i < nums.length; i++) 
    //     {
    //         if(nums[i] == target)
    //         {
    //             return i;
    //         }
    //     }
    //    return -1;

    int left = 0;
    int right = nums.length-1;
    while (left <= right) 
    {
        int mid = left + (right - left)/2;
       
            if(nums[mid] == target)
            {
                return mid;
            }
            else if(target > nums[mid])
            {
                left = mid + 1;
            }
            else
            {
                right = mid - 1;
            }
        
    }
    return -1;
    }
    public static void main(String[] args) 
    {
        int[] nums = {-1,0,3,5,9,12};
        int res = getIndex(nums, 2);
        System.out.println(res);
    }
}

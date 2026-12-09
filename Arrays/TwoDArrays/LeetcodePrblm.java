package ForwardTraversal;

public class LeetcodePrblm 
{
    //leetcode 69

    public int mySqrt(int x) 
    {
    int res = 0;
    for(int i = 0; i*i <= x ; i++)
    {   
        res = i;
    }
    return res;
} 
    //leetcode 35
     public int searchInsert(int[] nums, int target) 
    {
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] == target)
            {
                return i;
            }
            else if(nums[i] > target)
            {
                return i;
            }   
        }
        return nums.length;
    }
    //leetcode 704
    public int search(int[] nums, int target) 
    {
        if(nums == null || nums.length == 0)
        {
            return -1;
        }
        int leftInd = 0;
        int rightInd = nums.length-1;

        while(leftInd <= rightInd)
        {
            int mid = leftInd+(rightInd - leftInd)/2;

            if(nums[mid] == target)
            {
                return mid;
            }
            else if(target > nums[mid])
            {
                leftInd = mid+1;
            }
            else
            {
                rightInd = mid-1;
            }
        }

        return -1;
    }

    //leetcode 485
    public int findMaxConsecutiveOnes(int[] nums) 
    {
        int max = 0;
        int count = 0; 

        for(int i = 0; i < nums.length; i++)
        {     
            if(nums[i] == 1)
            {
                count++;
            } 
            else if(nums[i] == 0)
            {
                count = 0;
            } 
            if(count > max)
            {
                max = count;
            }  
        }   
        return max;
    }
   
    //leetcode 1672
     public int maximumWealth(int[][] accounts) 
    {
        int maxWealth = 0;

        for(int i = 0; i < accounts.length; i++)
        {
            int sum = 0;
            for(int j = 0; j < accounts[i].length; j++)
            {
                sum = sum + accounts[i][j];
            }
            if(sum > maxWealth)
            {
                maxWealth = sum;
            }
        }

        return maxWealth;
   
    }

    //leetcode 1342
    public int numberOfSteps(int num) 
    {
        int stepsCount = 0;
        while(num != 0)
        {
            stepsCount++;
            if(num % 2 == 0)
            {
                num = num / 2;
            } 
            else
            {
               num = num - 1;  
            }      
        }
        return stepsCount;
    }

    public static void main(String[] args) 
    {
        LeetcodePrblm obj = new LeetcodePrblm();
        int res = obj.numberOfSteps(14);
        System.out.println(res);
        int[][] nums = {{1,2,3},{3,2,1}};
        int res1 = obj.maximumWealth(nums);
        System.out.println(res1);
        int[] nums1 = {1,0,1,1,0,1};
        int res2 = obj.findMaxConsecutiveOnes(nums1);
        System.out.println(res2);
        int[] nums3 = {-1,0,3,5,9,12};
        int res4 = obj.search(nums3, 5);
        System.out.println(res4);
        int[] nums2 = {1,3,5,6};
        int res3 = obj.searchInsert(nums2, 7);
        System.out.println(res3);
    }
}

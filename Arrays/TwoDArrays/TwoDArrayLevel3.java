package ForwardTraversal;

public class TwoDArrayLevel3 
{
    public static void printtranspose(int[][] nums)
    {
        int[][] result = new int[nums[0].length][nums.length];

        for(int i = 0; i < nums.length; i++)
        {
            for(int j = 0; j < nums[i].length; j++)
            {
                result[j][i] = nums[i][j];
            }
        }
        System.out.println("transpose matrix");

        for(int i = 0 ; i < result.length ; i++)
        {
            for(int j = 0; j < result[i].length ; j++)
            {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public static void printCornerElements(int[][] nums)
    {
        for (int i = 0; i < nums.length; i++) 
        {
            for (int j = 0; j < nums[i].length; j++) 
            {
                if((i == 0 && j == 0) || (i ==0 && j == nums[i].length-1) || (i == nums.length-1 && j == 0) || (i == nums.length-1 && j == nums[i].length-1))
                {
                    System.out.print(nums[i][j]+ " ");
                }
            }
            System.out.println();
        }
    }

    public static void printBoundaryElement(int[][] nums)
    {
        for(int i = 0; i < nums.length; i++)
        {
            for(int j = 0; j < nums[i].length; j++)
            {
                if((i > 0 &&  i < nums.length-1) && (j > 0 && j < nums[i].length-1))
                {
                    continue;    
                }
                System.out.print(nums[i][j] +" ");
            }
            System.out.println();
        }
    }

    public static void reverseRows(int[][] nums)
    {
        for (int i = 0; i < nums.length; i++) 
        {
            int left = 0; 
            int right = nums[0].length-1;

            while (left < right) 
            {
                int temp = nums[i][left];
                nums[i][left] = nums[i][right];
                nums[i][right] = temp;

                left++;
                right--;
            }
        }
    }

    static void printArray(int[][] nums)
    {
        for (int i = 0; i < nums.length; i++) 
        {
            for (int j = 0; j < nums[0].length; j++) 
            {
                System.out.print(nums[i][j]+ " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) 
    {
        int[][] nums = {{3,5,9}, {7,6,2}, {4,8,1}};
        // reverseRows(nums);
        // printArray(nums);
        // printBoundaryElement(nums);
        // printCornerElements(nums);
        printtranspose(nums);
        

    }
}

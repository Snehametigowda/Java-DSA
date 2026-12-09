package ForwardTraversal;

public class TwoDArrayLevel2 
{

    public static  int[] getSumRowElements(int[][] nums)
    {
        int[] res = new int[nums.length];
        for (int row = 0; row < nums.length; row++) 
        {
            int sum = 0;
            for (int col = 0; col < nums[row].length; col++) 
            {
                sum += nums[row][col];
            }
            res[row] = sum;
        }
        return res;
    }

     public static  int[] getSumColElements(int[][] nums)
     {
        int[] res = new int[nums[0].length];
         for (int col = 0; col < nums[0].length; col++) 
        {
            int sum = 0;
            for (int row = 0; row < nums.length; row++) 
            {
                sum += nums[row][col];
            }
            res[col] = sum;
        }
        return res;

     }


    public static int getSumElements(int[][] nums)
    {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) 
        {
            for (int j = 0; j < nums[i].length; j++) 
            {
                sum = sum + nums[i][j];
            }
        }
        return sum;
    }

    public static int getMax(int[][] nums)
    {
        int max = nums[0][0];
        for (int i = 0; i < nums.length; i++) 
        {
            for (int j = 0; j < nums[i].length; j++) 
            {
                if(nums[i][j] > max)
                {
                    max = nums[i][j];
                }
            }
            
        }
        return max;
    }

    public static int getMin(int[][] nums)
    {
        int min = nums[0][0]; //integer.Max_value

        for (int i = 0; i < nums.length; i++) 
        {
            for (int j = 0; j < nums[i].length; j++) 
            {
                if(nums[i][j] < min)
                {
                    min = nums[i][j];
                }
            }
        }
        return min;
    }

    public static int[] getEvenAndOddCount(int[][] nums)
    {
        int evenCount = 0;
        int oddCount = 0;
        for (int i = 0; i < nums.length; i++) 
        {
            for (int j = 0; j < nums[i].length; j++) 
            {
                if(nums[i][j] % 2 == 0)
                {
                    evenCount++;
                }
                else
                {
                    oddCount++;
                }
            }
        }
        return new int[]{evenCount,oddCount};
    }

    public static boolean isKeyPresent(int[][] nums, int key)
    {
        boolean flag = false;
        for (int i = 0; i < nums.length; i++) 
        {
            for(int j = 0; j < nums[i].length; j++)
            {
                if(nums[i][j] == key)
                {
                    flag = true;
                }
            }
        }
        return flag;
    }

    public static int getSumOfMainDiagonal(int[][] nums)
    {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) 
        {
            sum += nums[i][i];
        }
        return sum;
    }

    public static int getSumOfSecDiagonal(int[][] nums)
    {
        int sum = 0;
        int j = nums[0].length-1;

        for(int i = 0; i < nums.length; i++)
        {
            sum += nums[i][j];
            j--;
        }
        return sum;
    }
    
    public static void main(String[] args) 
    {
        int[][] nums = {{3,5,9}, {7,6,2}, {4,8,1}};
        int res = getSumElements(nums);
        System.out.println("sum = " + res);
        int res1 = getMax(nums);
        System.out.println("max = " + res1);
        int res2 = getMin(nums);
        System.out.println("min = "+ res2);

        int[] res3 = getEvenAndOddCount(nums);
        //  System.out.println(Arrays.toString(res3));
         System.out.println("Even count = " + res3[0]);
         System.out.println("Odd count = " + res3[1]);

        boolean res4 = isKeyPresent(nums, 11);
        System.out.println(res4);

        //
        int res5 = getSumOfMainDiagonal(nums);
        System.out.println("sum of main diagonal = "+ res5);
        int res6 = getSumOfSecDiagonal(nums);
        System.out.println("sum of secondary diagonal = "+ res6);
       
        int[] res7 = getSumRowElements(nums);
        for (int i = 0; i < res7.length; i++) 
        {
            System.out.println("row "+ i + " : "+ res7[i]);
        }

        int[] res8 = getSumColElements(nums);
        for (int i = 0; i < res8.length; i++) 
        {
            System.out.println("col "+ i + " : "+ res8[i]);
        }
            
       
    }
}

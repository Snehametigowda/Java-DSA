

import java.util.Scanner;

public class TwoDArraySwapAddTranspose
{
    //inplace transpose
    public static void inplaceTranspose(int[][] nums)
    {
        // edge case
        if(nums == null || nums.length == 0)
        {
            return;
        }
        
       
        for (int i = 0; i < nums.length; i++) 
        {
            //square or not
           if(nums.length != nums[0].length)
           {
             return;
           }

           int j = i + 1;
           while (j < nums[i].length) 
           {
              //swappig
              int temp = nums[i][j];
              nums[i][j] = nums[j][i];
              nums[j][i] = temp;
              j++;
           }
            
        }
       
    }

    // add two matrices
    public  int[][] AddTwoMatrices(int[][] a , int[][] b)
    {
        // edge case
        if (a == null || b == null) 
        {
            return new int[0][0];
        }

        
        int[][] res = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) 
        {
            //edge case
            if(a.length != b.length || a[i].length != b[i].length)
            {
            return new int[0][0];
            }
            // add two matrices elements and store in res matrix
            for (int j = 0; j < a[0].length; j++) 
            {
                res[i][j] = a[i][j] + b[i][j];
            }
        }
        return res;

    }

    //column swap
    public void swapColumn(int[][] nums)
    {
        // edge case
        if(nums == null || nums.length == 0)
        {
            return ;
        }

        int first = 0;
        int last = nums[0].length-1;

        for (int i = 0; i < nums.length; i++) 
        {
            int temp = nums[i][first];
            nums[i][first] = nums[i][last];
            nums[i][last] = temp;
        }
    }
    //row swap
    public static void swapRow(int[][] nums)
    {   
        // edge case
        if(nums == null || nums.length == 0)
        {
            return ;
        }

        int first = 0;
        int last = nums.length-1;
        int i = 0; 
        while(i < nums[0].length) 
        {
            int temp = nums[first][i];
            nums[first][i] = nums[last][i];
            nums[last][i] = temp;
            i++;
        }
    }

    static void printArray(int[][] nums)
    {
        if(nums == null)
        {
            return ;

        }
        for (int i = 0; i < nums.length; i++)
        {
            for (int j = 0; j < nums[i].length; j++) 
            {
                System.out.print(nums[i][j]+ " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) 
    {
        TwoDArraySwapAddTranspose obj = new TwoDArraySwapAddTranspose();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows:");
        int rows = sc.nextInt();
        System.out.println("enter cols: ");
        int cols = sc.nextInt();

        int[][] nums = new int[rows][cols];

        for (int i = 0; i < rows; i++) 
        {
            for (int j = 0; j < cols; j++) 
            {
                nums[i][j] = sc.nextInt();
            }  
            System.out.println();  
        }

        // row swap
        System.out.println("row swap");
        swapRow(nums);
        printArray(nums);

        //column swap
        System.out.println("column swap");
        obj.swapColumn(nums);
        printArray(nums);

       // addition of two matrices
        int[][] a = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] b = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

        // int[][] a = null;
        // int[][] b = null;

        // int[][] a = {{}};
        // int[][] b = {{}};

        // int[][] a = {{1, 2, 3}, {7, 8, 9}};
        // int[][] b = {{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};

        // int[][] a = {{1, 2, 3}, {4, 6}, {7, 8, 9}};
        // int[][] b = {{1}, {0, 1, 0}, {0, 0, 1}};

       int[][] result = obj.AddTwoMatrices(a, b);
       for (int i = 0; i < result.length; i++) 
       {
         for (int j = 0; j < result[i].length; j++)
        {
            System.out.print(result[i][j]+ " ");
        }
        System.out.println();
       }

      //inplace transpose
      int[][] nums1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    //   int[][] nums1 = {{1, 2, 3}, {7, 8, 9}};
    //   int[][] nums1 = {{0, 0, 0}, {-4, -5, -6}, {7, 8, 9}};
    //   int[][] nums1 = {{}};
    //   int[][] nums1 = {{5}};
    //   int[][] nums1 = null;
    //   int[][] nums1 = {{-1,2},{3,-4}};
      inplaceTranspose(nums1);
      printArray(nums1);
      
      sc.close();

    }
}

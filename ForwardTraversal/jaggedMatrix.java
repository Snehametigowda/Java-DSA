package ForwardTraversal;

public class jaggedMatrix 
{
    public static void multiMattrix(int[][] num1, int[][] num2)
    {
        if(num1 == null || num2 == null|| num1.length == 0|| num2.length == 0)
        {
            return ;
        }
        int[][] res = new int[num1.length][num2[0].length];
        for (int i = 0; i < num1.length; i++) 
        {
            for (int j = 0; j < num2[0].length; j++) 
            {
                for (int k = 0; k < num1[0].length; k++) 
                {
                    res[i][j] += num1[i][k] * num2[k][j];
                }
            }
        } 
        for (int i = 0; i < res.length; i++) 
        {
            for (int j = 0; j < res.length; j++) 
            {
                System.out.print(res[i][j]+ " ");
            }
            System.out.println();
        }
    }
   
   
    public static void main(String[] args) 
    {
        int[][] num1 = {{1,2,3},{4,5,6},{7,8,9}};
        int[][] num2 = {{1,0,0},{0,1,0},{0,0,1}};
        multiMattrix(num1, num2);
        
    }
}

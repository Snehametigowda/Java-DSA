package ForwardTraversal;

public class TwoDArray 
{
    //print main daigonal
     static void printMainDaigonal(int[][] arr)
    {
        System.out.println("main daigonal");
        for (int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i][i]+" ");
        }
        System.out.println();
    }
    
    //print secondary daigonal
    static void printSecDiagonal(int[][] arr)
    {
        System.out.println("secondary daigonal");
        int j = arr[0].length-1;
        for (int i = 0; i < arr.length; i++) 
        {
            System.out.println(arr[i][j]+ " ");
            j--;
        }
        System.out.println();
    }

    //print first coulumn
    static  void printFirstColumn(int[][] arr)
    {
        System.out.println("first coulumn");
        for (int i = 0; i < arr.length; i++) 
        {
            System.out.println(arr[i][0]);
        }
        System.out.println();
    }

     //print last column
    static  void printLastColumn(int[][] arr)
    {
        int lastcolumn = arr[0].length-1;
        System.out.println("last column");

        for (int i = 0; i < arr.length; i++) 
        {
            System.out.println(arr[i][lastcolumn]);
        }
        System.out.println();
    }

    // print first row
    static void printfirstRow(int[][] arr)
    {
        System.out.print("first row : ");
        for(int j = 0; j < arr[0].length; j++)
        {
            System.out.print(arr[0][j]+" ");
        }
        System.out.println();  
    }
    //print last row
     static void printLastRow(int[][] arr)
    {
        int lastrow = arr.length-1;
        System.out.print("last row : ");
        for(int j = 0; j < arr[0].length; j++)
        {
            System.out.print(arr[lastrow][j]+" ");
        }
        System.out.println();    
    }

    //print column count
    static void printColumnCount(int[][] arr)
    {
        System.out.println("column count = "+arr[0].length);
    }
    //print row count
    static void printRowCount(int[][] arr)
    {
        System.out.println("Row Count = "+arr.length);
    }

    //print row adress
    static void printRowAdress(int[][] arr)
    {
        System.out.println("Row Adress");
        for(int i = 0; i < arr.length; i++)
        {
            System.out.println("Row "+ i + " adress "+arr[i]+ " ");
        }
        System.out.println();
    }
   
    //print adress
    static void printAdressOfMatrix(int[][] arr)
    {
        System.out.println("Matrix Address: " + arr);
        System.out.println();
    }

    //print matrix
    static void printMatrix(int[][] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            for(int j = 0; j < arr[0].length; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    

    public static void main(String[] args) 
    {
        int[][] arr = {{3,5,9},{7,6,2},{4,8,1}};
        printMatrix(arr);

        //address of matrix
        printAdressOfMatrix(arr);

        //row address
        printRowAdress(arr);

        //column address
        printRowCount(arr); 
        System.out.println();

        //column count
        printColumnCount(arr);
        System.out.println();

        //print first row
        printfirstRow(arr);
        System.out.println();

        //print last row
        printLastRow(arr);
        System.out.println();
       
        //print first column
        printFirstColumn(arr);
       
        //print last column
        printLastColumn(arr);
        
        //main diagonal
        printMainDaigonal(arr);

        //secondary diagonal
        printSecDiagonal(arr);

    }
}

package ArrayPractice.ArraysPrograms;


public class TraverseTech 
{
    void printRevArray(int[] nums)
    {
        for (int i = nums.length-1; i >= 0; i--)  // right to left
        {
            System.out.println(nums[i]+" ");
        }
    }

    void printIndexAndValue(int[] nums)
    {
        System.out.println("\n\n print Index and Values");
        for (int i = 0; i < nums.length; i++) 
        {
            System.out.println(" index: "+ i + " value: "+ nums[i]);
        }
    }

    void printFirstHalf(int[] nums)
    {
        System.out.println("\n\nprint first Half Index and Values");
        for (int i = 0; i < nums.length/2; i++) 
      //for(int i =0; i <= nums.lenghth-1/2; i++)  we can use this also
        {
            System.out.println("index: "+ i + " value: "+ nums[i]);
        }
    }

    void printSecondHalf(int[]nums)
    {
        System.out.println("\n\nprint second Half Index and Values");
        for (int i = nums.length/2; i < nums.length; i++) 
        {
            System.out.println("index: "+ i + " value: "+ nums[i]);
        }
    }

    // alt from first
    void printAlternateFromStart(int[] nums)
    {
        for(int i = 1; i < nums.length; i+=2)
        {
            System.out.println(nums[i]+ " ");
        }
    }

    // Alt from end
    void  printAlternateFromEnd(int[] nums)
    {
        
        for(int i = nums.length-1 ; i >= 0; i-=2)
        {
            System.out.println( nums[i]+ " ");
        }
    }

    void PrintEvenIndex(int[] nums)
    {
        System.out.println("\n\nEven Indexed Values: ");
        for (int i = 0; i < nums.length; i++) 
        {
            if(i % 2 == 0)
            {
                System.out.println(nums[i]); // print if index is even
            }
        }
    }

    void PrintOddIndex(int[] nums)
    {
        System.out.println("\n\nOdd Indexed Values: ");
        for (int i = 0; i < nums.length; i++) 
        {
            if(i % 2 == 1)
            {
                System.out.println(nums[i]); // print if index is odd
            }
        }
    }

    // print Greater than given number

    void printGreaterThanGiven(int[] nums, int number)
    {

        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] > number)
            {
                System.out.println(nums[i]+" ");
            }
        }
    }

    //less than

    //Between Given Elements
    void printBetweenGivenElements(int[] nums, int num1, int num2)
    {
        System.out.println("\n\n");
        for (int i = 0; i < nums.length; i++) 
        {
            if(nums[i] > num1 && nums[i] < num2)
            {
                System.out.println(nums[i]+ " ");
            }
        }

    }

    //Div by num

     void DivByNum(int[] nums, int number)
    {
        System.out.println("\n\n");
        for (int i = 0; i < nums.length; i++) 
        {
            if(nums[i] % number == 0)
            {
                System.out.println(nums[i]+ " ");
            }
        }

    }

    // SecondHalf Array
    void printSecondHalfArray(int[] nums)
    {
        System.out.println("Second Half Array");
        for(int i = nums.length/2; i < nums.length; i++)
        {
            System.out.println(nums[i]+ " ");
        }
    }

    //less than 30
    void printLessThanGiven(int[] nums)
    {
        System.out.println("print Less Than Given");
        for (int i = 0; i < nums.length; i++) 
        {
            if(nums[i] < 30)
            {
                System.out.println(nums[i]+ " ");
            }           
        }
    }

    //multipleOf20
    void printMultipleOf20(int[] nums)
    {
        System.out.println("Multiple Of 20");
        for (int i = 0; i < nums.length; i++) 
        {
            if(nums[i] % 20 == 0)
            {
                System.out.println(nums[i]+ " ");
            }
        }
    }

    //even elements
    void printEvenElements(int[] nums)
    {
        System.out.println("Even Elements");
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] % 2 == 0)
            {
                System.out.println(nums[i] + " ");
            }
        }
    }

    //odd elements
    void printOddElements(int[] nums)
    {
        System.out.println("Odd Elements");
        for (int i = 0; i < nums.length; i++) 
        {
            if(nums[i] % 2 == 1)
            {
                System.out.println(nums[i]+ " ");
            }
        }
    }

    
    public static void main(String[] args) 
    {
        TraverseTech obj = new TraverseTech();

        int[] nums = {10, 20, 30, 35, 40};
        int number = 10;
        int num1 = 10 ;
        int num2 = 40;
        int number1 = 20;

        obj.printRevArray(nums);
        obj.printIndexAndValue(nums);
        obj.printFirstHalf(nums);
        obj.printSecondHalf(nums);
        obj.printAlternateFromStart(nums);
        obj.printAlternateFromEnd(nums);
        obj.PrintEvenIndex(nums);
        obj.PrintOddIndex(nums);
        obj.printGreaterThanGiven(nums, number);
        obj.printBetweenGivenElements(nums, num1, num2);
        obj.DivByNum(nums, number1);
        //home work
        obj.printSecondHalfArray(nums);
        obj.printLessThanGiven(nums);
        obj.printMultipleOf20(nums);
        obj.printEvenElements(nums);
        obj.printOddElements(nums);

    }
}

package ArrayPractice;

public class Difference 
{
    public int getDiffLargeSmall(int[] numbers)
    {
        //test case
        if(numbers == null || numbers.length == 0)
        {
            return -1;
        }

        int largest = numbers[0];
        int smallest = numbers[0];

        for(int i = 1; i < numbers.length; i++)
        {
            //largest
            if(numbers[i] > largest)
            {
                largest = numbers[i];
            }

            //smallest
            else if(numbers[i] < smallest)
            {
                smallest = numbers[i];
            }
        }

        //difference
        int difference = largest - smallest;

        return difference;
    }
    

    public static void main(String[] args) 
    {
        // int[] numbers = {14, 3, 27, 9};        //24
        int[] numbers = {};                       //-1
        // int[] numbers = null;                  //-1
        // int[] numbers = {-14, 3, 27, -9};      //41
        // int[] numbers = {-14, -3, -27, -9};    //24
        // int[] numbers = {14};                  //0
        // int[] numbers = { -3};                 //0
        // int[] numbers = {0, 0, 0, 0};          //0
        // int[] numbers = {14, 27, 27, 9};       //18
        // int[] numbers = {14, 3, 3, 9};         //11
        

       


        Difference obj = new Difference();
        int res = obj.getDiffLargeSmall(numbers);
        System.out.println(res);
    }
}

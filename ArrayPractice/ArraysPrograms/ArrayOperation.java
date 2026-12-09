package ArrayPractice.ArraysPrograms;

public class ArrayOperation 
{
    //Blue print
    int[] array;
    int length;
    int rtIndex;  // this is size of array = no of elements in an array

    public ArrayOperation()
    {
        //decoration
        length = 5;
        array = new int[length];
        rtIndex = 0;
    }
   
    // Insert At End
    public void insertAtEnd(int value)
    {
        //Array is full
        if(rtIndex == length)
        {
            System.out.println("Array Is Full");
            return ;
        }
        else
        {
            array[rtIndex] = value;
            rtIndex++;
        }

    }

    //Insert At start

    public void InsertAtStart(int value)
    {
        if(rtIndex == length)
        {
            System.out.println("array is full");
            return ;
        }
        else
        {
            //shift Elements
            for(int i = rtIndex-1; i >= 0; i--)
            {
                array[i+1] = array[i]; 
            }
            //insert
            array[0] = value;
            rtIndex++;  //inscrease size as u have inserted one extra  element
        }
    }

    // Insert at postion
    public void insertAtPosition(int position, int value)
    {
        if(rtIndex == length)
        {
            System.out.println("array is full");
            return ;
        }
        // edge case 2
        if(position < 0 || position > rtIndex )
        {
            System.out.println("Invalid position");
            return ;
        }
        // shift and insert
        for(int i = rtIndex-1; i >= position; i--)
        {
            array[i+1] =array[i];
        }
        array[position] = value;
        rtIndex++;
    }

    //Deletion 

    //Delete from end
    public void deleteFromEnd()
    {
        if(rtIndex == 0)
        {
            System.out.println("Empty");
            return ;
        }

        rtIndex--;
        array[rtIndex] = 0;
    }

    // delete at start
    public  void deletefromStart()
    {
        if(rtIndex== 0)
        {
            System.out.println("Empty");
            return ;
        }

        for (int i = 0; i < rtIndex-1; i++) 
        {
            array[i] = array[i+1];
        }
        rtIndex--;
        array[rtIndex] = 0;
    }

    //Delete At any position

    public void deleteFromAnyPosition(int position)
    {
        if(rtIndex == 0)
        {
            System.out.println("empty");
            return ;
        }

        if(position < 0 || position > rtIndex)
        {
            System.out.println("Invalid postion");
        }

        for(int i = position ; i < rtIndex-1; i++)
        {
            array[i] = array[i+1];
        }
        rtIndex--;
        array[rtIndex] = 0;
    }

    public void  printElements()
    {
        System.err.println("index\tValue");
        for(int i = 0; i < length; i++)
        {
            System.out.println(i+"\t"+array[i]);
        }
        System.out.println("size: "+ rtIndex);
        System.out.println();
    }

    
    
}  
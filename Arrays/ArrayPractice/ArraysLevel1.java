
public class ArraysLevel1 
{
  // Method - 1 : Print all elements --> Traversing an array
  void printElements(int[] arr)
  {
    for(int i = 0; i < arr.length; i++)
    {
        System.out.print(arr[i]+ " ");
    }
  }

  //method - 2 : print first , middle and last -- index based access

  void  printFirstMidlast(int[] arr)
  {
    System.out.println("first: "+ arr[0]);
    System.out.println("middle: " + arr[arr.length/2]);
    System.out.println("last: " + arr[arr.length-1]);
  }

  //method - 3 : print length of an array

  void printLength(int[] arr)
  {
    System.out.println(arr.length);
    System.out.println(arr);
  }

  //method - 4 : Modify third element -- update array
  void modifyArray(int[] arr)//10, 20, 30, 40
  {
    arr[2] = 100;// 10, 20, 100, 40

    System.out.println("After modifying");
    for(int i = 0; i < arr.length; i++)
    {
        System.out.print(arr[i]+ " ");
    }
    System.out.println();
  }
  

  // method - 5 : Demo reference Copy
  void referenceCopy(int[] arr)
  {
    int[] copy = arr;

    System.out.println("Before");

    for(int i = 0; i < arr.length; i++)
    {
        System.out.print(arr[i]+ " ");
    }

    copy[0] = 100;

    System.out.println();
    System.out.println("after");

    for(int i = 0; i < arr.length; i++)
    {
        System.out.print(arr[i]+ " ");
    }
    System.out.println();
  }

  // method - 6 : different types of arrays
  void differentTypeArrays(int[] numbers,
                          double[] salary, 
                          char[] grades,
                          boolean[] status,
                          String[] names)
{
    System.out.println("Integer Array");
    for(int i = 0; i < numbers.length; i++)
    {
        System.out.print(numbers[i]+ " ");
    }
    System.out.println();
   // reverse array
     for(int j = numbers.length-1; j >= 0; j--)
    {
        System.out.print(numbers[j]+ " ");
    }

    System.out.println("Double Array");
    for(int i = 0; i < salary.length; i++)
    {
        System.out.println(salary[i]);
    }

    System.out.println("char Array");
    for(int i = 0; i < grades.length; i++)
    {
        System.out.println(grades[i]);
    }

    System.out.println("boolean. Array");
    for(int i = 0; i < status.length; i++)
    {
        System.out.println(status[i]);
    }

    System.out.println("string Array");
    for(int i = 0; i < names.length; i++)
    {
        System.out.println(names[i]);
    }


    //home work: print rest of them as above
}

//method - 7 : Empty Array

void emptyArray(int[] a)
{
    System.out.println("empty Array");
    System.out.println("length: " +a.length);
    for(int i = 0; i < a.length; i++)
    {
        System.out.println(a[i]);
    }

}

// method - 8 : null Array

void nullArray(int[] b)
{
    System.out.println("null");
    System.out.println(b);
}

  public static void main(String[] args)
  {
    ArraysLevel1 obj = new ArraysLevel1();
    int[] arr = {10, 20, 30, 40, 50};  //hard code
   // method - 1
    obj.printElements(arr);
   // method - 2
    obj.printFirstMidlast(arr);

    // method - 3
    obj.printLength(arr);
    // method - 4
    obj.modifyArray(arr);

    //method - 5
    obj.referenceCopy(arr);
    //methods - 6
    int[] numbers = {11, 12, 13};
    double[] salaries = {25000, 35000.25};
    char[] grades = {'A', 'B', 'C'};
    boolean[] status = {true, false, true};
    String[] names ={"Sneha", "Keerthi"};

    obj.differentTypeArrays(numbers, salaries, grades, status, names);

    //method - 7
    int[] a = {};
    obj.emptyArray(a);


    int[] b = null;
    obj.nullArray(b);


  }
    
}
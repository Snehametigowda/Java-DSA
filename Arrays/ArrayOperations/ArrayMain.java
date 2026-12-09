package ArrayPractice.ArraysPrograms;

public class ArrayOper1 {
     public static void main(String[] args) 
    {
        // memory created
        ArrayOperation myArray = new ArrayOperation();
        System.out.println("Initial Array");
        myArray.printElements();
        myArray.insertAtEnd(10);
        myArray.insertAtEnd(20);
       
        System.out.println("After inserting 10 and 20 at end");
        myArray.printElements();

        myArray.InsertAtStart(5);

        System.out.println("\nAfter inserting 5 at the start");
        myArray.printElements();

        myArray.insertAtPosition(2, 15);

        System.out.println("\nAfter inserting 15 at the position 2");
        myArray.printElements();

        //invalid positions
        myArray.insertAtPosition(-1, 99);
        myArray.insertAtPosition(7, 100);
         myArray.printElements();

         // array is full

         myArray.InsertAtStart(35);
         myArray.insertAtEnd(45);
         myArray.insertAtPosition(2, 56);
         myArray.printElements();

         System.out.println("After Deleting");
         myArray.deleteFromEnd();
          myArray.printElements();
          System.out.println("After Deleting");
         myArray.deletefromStart();
          myArray.printElements();
         System.out.println("delete element position at 1");
         myArray.deleteFromAnyPosition(1);
         myArray.printElements();



    }


}

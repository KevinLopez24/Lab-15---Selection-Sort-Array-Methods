/********************************************
*	AUTHOR:	<name>
* COLLABORATORS: <names>
*	COURSE:	CS 111 Intro to CS I - Java
*	LAST MODIFIED:	<date>
********************************************/

public class Main
{
  public static void main(String[] args)
  {
    int[] numbers = {12, 16, 26, 42, 53, 77, 84};

    System.out.println("Original Array:");
    System.out.println(ArrayMethods.arrayString(numbers));

    ArrayMethods.reverse(numbers);
    System.out.println("Reversed Array:");
    System.out.println(ArrayMethods.arrayString(numbers));

    ArrayMethods.selectionSort(numbers);
    System.out.println("Sorted Array:");
    System.out.println(ArrayMethods.arrayString(numbers));
  }
}
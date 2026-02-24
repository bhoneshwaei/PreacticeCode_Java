
/*
 Sorting Element in an Array using Java:--
 
 What is sorting-- Sorting refer to the process of arraging data in s specific order,
 typically in ascending or desceding order.
 Sorting makes data easier to serach, analyze, and visualize.
 Sorting algorithan differ basesd on performances, meomery usage , and the way they handle equal elements(stability).


 Example-- Given an array  of integers, sort the element in asceding order using diffent sorting techniques in java.

 This problem statement can be resolved by following sorting techinques..

 1.Bubble sort
 2.selection sort
 3.Insertion sort
 4.Array.sort()(Built-in java utility)
 5.Merge sort
 6.quick sort
*/

/*
1.Buddle Sort Technique for sorting element--
 Algoritham: 
  1. Iterate over the array multiple times.
  2.In each interation, compare element and swap them if they are in the wrong order.
  3.continue the process until the array is fully sortrd..


*/
import java.util.Arrays;
import java.lang.reflect.Array;

public class SorttingElement {


    public static void Bubblesort(int []arr)
    {
         int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

/* 
2.Selecttion sort Technique for sorting elements
Algorithm: 
- Traverse the array to find the smallest element.
- Swap it with the element at the beginning.
- Move the boundary of the sorted subarray one eleement forward.
- Repeat until the entire array is sorted.
*/
public static void selectionSort(int[] arr)
{
    int n = arr.length;
    for(int i=0;i<n-1;i++)
    {
        int minIndex = i;
        for(int j = i+1;j <n; j++)
        {
            if (arr[j]<arr[minIndex]) {
                minIndex =j;
            }
        }
        int temp = arr[i];
        arr[i] = arr[minIndex];
        arr[minIndex] = temp;
    }
}

    /*
    3.Insertion sort Technique for sorting
    Algorithm:
    -start fromthe second element.
    -caompare the current element with its predecessors.
    -shift the element that are grateer than the current element.
    -Insert the current element at its correct position
    */

     public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) { int key = arr[i]; int j = i - 1; while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }

        
        /*4.  Arrays.sort(): Built in Method
        Algorithem:
        -This method uses pivot Quicksort for primitive types, 
        offering exvellent performances.

        import java.util.Arrays;

public class BuiltInSort {
    public static void main(String[] args) {
        int[] array = {7, 3, 9, 2, 8};
        Arrays.sort(array);
        for (int num : array) {
            System.out.print(num + " ");
        }
    }
}
 */
/*
5. Merge Sort for sorting element
Algorithm:
 -Divide the array into halves.
 -Recursives sort both halves.
 -merge the mosrth halves.

*/
        
        

}
public static void main(String[] args)
{
    //1.
    int[] array ={ 5,2,9,1,5,6};
    Bubblesort(array);
    for( int num : array)
    {
        System.err.print(num+" ");
    }

    //2.Selecttion sort Technique for sorting elements
    int[] array1 = {29,10,14,37,13};
    selectionSort(array1);
    for(int num : array1)
    {
        System.err.print(num+" ");
    }

    //3. Insertion Sort Technique for Sorting
    int[] array3 = {12, 11, 13, 5, 6};
    
        insertionSort(array3);
        for (int num : array3) {
            System.out.print(num + " ");
        }

}
}
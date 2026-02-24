/*
Java program to replace each element by its rank in the given array
Here in this program we will learn about Java Program to replace each element by
its rank in the given array and discussed it. Given an array of distinct integers,
we need to replace each element of the array with its rank. The minimum value element will have the highest rank in the Array

**Method Discussed:
 -Using Naive approach
 -Using Hash-map.

 1. Using Navive Approach.
 -Create a copy of the given input array
 -sort the copied array.
 -Run a neasted loop and find the position of the given array element in sorted array.
 -And replace the element with the position.
 -print the modifed input array.

 2.Using Hash-Map
 - Copy the given arr[]
 -Then sort that copied array in asceding order.
 -Then traverse in the copied rarray and put their rank in Hash map by taking a rank variable.
 -If the element is not present then update rank the element in Harsh-map and increment rank variable as well.
 -traverse the given array arr[] assign the rank of each element using the rank sorted in Harsh map.

*/
import java.util.*;

public class ReplaceElementRankArrary {

    static void changeArray(int[]input)
    {

    //copy input array into newArray
    int newArray[]= Arrays.copyOfRange(input, 0,input.length);

    //sort newArray[]in ascending order
    Arrays.sort(newArray);
    for(int i=0;i<input.length;i++)
    {
        for(int j=0;j< input.length;j++)
        {
            if (newArray[j]==input[i]) {
                
                input[i] = j+1;
                break;
            }
        }
    }
    }
   /*
   2. Using Hash-map
    -Copy the given arr[]
    -The sort that copied array in asceding order.
    -Then traverse in the copied array and put their rank in hash map by taking a rank variable.
    -If the element is not present then update rank of the element inHarsh-map and increment variable as well.
    -Traverse the given arr[]assign the rank of each element using the rank stored in Harsh map.

    */
   static void hashmapChangeArray(int[] input) {

        // Step 1: Copy array
        int[] newArray = Arrays.copyOf(input, input.length);

        // Step 2: Sort copied array
        Arrays.sort(newArray);

        // Step 3: Create HashMap to store element -> rank
        HashMap<Integer, Integer> rankMap = new HashMap<>();

        int rank = 1;
    // Step 4: Assign ranks
        for (int i = 0; i < newArray.length; i++) {
            if (!rankMap.containsKey(newArray[i])) {
                rankMap.put(newArray[i], rank);
                rank++;
            }
        }

        // Step 5: Replace original array elements with rank
        for (int i = 0; i < input.length; i++) {
            input[i] = rankMap.get(input[i]);
        }
    }

public static void main(String[] args) {
    //1. Method-
    //Given array arr[]
    int[]arr={100,2,4,43,90,2};
    //Fuction call
    changeArray(arr);
    //Print the array elements
    System.out.println(Arrays.toString(arr));

    //2. Methods-
    int[] arr1 = {100, 2, 4, 43, 90, 2};
        hashmapChangeArray(arr1);
        System.out.println(Arrays.toString(arr1));


}
}

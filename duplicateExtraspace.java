/*

In this method we will not use extra space.

Create a function say duplicate that will return the index value.
if(n==0) or (n==1) then return n.
Otherwise take a variable say j set j =0;
Run a loop from index 0 to n-1
If(arr[i]!=arr[i+1]), Then set arr[j++] = arr[i]
Finally, return the value of j
Time and Space Complexity :
Time Complexity : O(n)
Space Complexity : O(1)

*/


public class duplicateExtraspace {
    
   static int removeDuplicates(int arr[], int n)
   {
      if (n==0 || n==1)
         return n;
int j = 0;
for (int i=0; i<n-1; i++)
if (arr[i] != arr[i+1])
arr[j++] = arr[i];
arr[j++] = arr[n-1];

return j;
}

    public static void main(String[] args) {
        int arr[] = {10, 20, 20, 30, 40, 40, 40, 50, 50};
        int n = arr.length;

        n = removeDuplicates(arr, n);
for (int i=0; i<n; i++)
System.out.print(arr[i]+" ");
        
    
    }
    
}

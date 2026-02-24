/*
Common elements In three sorted arrays in Java

find the common elements in three sorted arrays in Java programming language. We are given with three arrays sorted in non-decreasing order, 
and we need to print all common elements in these arrays.
Input:

ar1[] = {1, 5, 5}
ar2[] = {3, 4, 5, 5, 10}
ar3[] = {5, 5, 10, 20}

Output: 5  5
*/
/*Let’s discuss the Brute force approach to find the common elements in the given three arrays. So, to find them we iterate over one array and for every i-th element we, check whether that i-th element is present in another two arrays or not if it is present then we will print that element otherwise check for another element.*/
//Find common Element**

public class ElemntOfThreeSortArray {

    // This function prints common elements
    void findCommon(int ar1[], int ar2[], int ar3[]) {

        int i = 0, j = 0, k = 0;

        while (i < ar1.length && j < ar2.length && k < ar3.length) {

            // If all three elements are equal
            if (ar1[i] == ar2[j] && ar2[j] == ar3[k]) {
                System.out.println(ar1[i]);
                i++;
                j++;
                k++;
            }
            // ar1 element is smallest
            else if (ar1[i] < ar2[j]) {
                i++;
            }
            // ar2 element is smallest
            else if (ar2[j] < ar3[k]) {
                j++;
            }
            // ar3 element is smallest
            else {
                k++;
            }
        }
    }

    // Driver code
    public static void main(String args[]) {

        ElemntOfThreeSortArray ab = new ElemntOfThreeSortArray();

        int ar1[] = {1, 5, 10, 20, 40, 80};
        int ar2[] = {6, 7, 20, 80, 100};
        int ar3[] = {3, 4, 15, 20, 30, 70, 80, 120};

        System.out.println("Common elements are:");
        ab.findCommon(ar1, ar2, ar3);
    }
}
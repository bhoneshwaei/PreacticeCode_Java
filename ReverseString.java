
/*
Java Program to Reverse a String

-Reversing a string is a technique so that the 1st character becomes the last character and so on.
-Suppose we have a string called “prepinsta” so we have to find 
reverse of that string is “atsniperp” we can do this in two way by using reverse method of StringBuilder class and by using normal for loop with charAt() method
*/

/*Reversing a string is a common programming task that helps in understanding Java’s String handling, manipulation, and built in methods. Whether you’re preparing for coding interviews or brushing up on Java fundamentals, mastering different ways to reverse a string is essential.*/

/*Method 1: Using String Builder’s reverse() Method
 -The easiest and most efficient way to reverse string in java using the StringBuilder class. */
 /*Method 2: Using a For Loop (Manual Reversal)
Ideal for beginners who want to understand how strings work at a character level. */

class ReverseString {

    // Method 1: Reverse string using loop
    static String reverseUsingLoop(String original) {
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }
        return reversed;
    }

    // Method 2: Reverse string using StringBuilder
    static String reverseUsingStringBuilder(String original) {
        StringBuilder sb = new StringBuilder(original);
        return sb.reverse().toString();
    }

    public static void main(String[] args) {

        String original = "PrepInsta";

        System.out.println("Reverse using loop: " 
                            + reverseUsingLoop(original));

        System.out.println("Reverse using StringBuilder: " 
                            + reverseUsingStringBuilder(original));
    }
}



/*OUTPUT:
 Reverse using loop: atsnIperP
Reverse using StringBuilder: atsnIperP
*/

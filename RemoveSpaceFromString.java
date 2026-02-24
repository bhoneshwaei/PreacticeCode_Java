/*
Java program to Remove spaces from a string

Here we will store the string in a character array lets say s and that original string will contain the spaces in between.
Example:
 - Input String:"Prep insta"
 - Output String:"Prepinsta"

Create 2 methods to remove spaces from a string:
Using split()
Using char[]

 Algorithm:
  - Take string input from user and store it in the variable call "S"
  - After that convert that string to char array using toCharArray()method.
  - Make a string buffer objebt and run the for loop star from i=0 to i<c.length.
  -Check if( (c[i] != ‘ ‘) && (c[i]!= ‘\t’ )) append that charecter to string buffer and adter that simply print string buffer.


*/
import java.util.*;
public class RemoveSpaceFromString {

    // Method 1: Remove spaces using split()
    static String removeSpacesUsingSplit(String s) {
        StringBuffer sb = new StringBuffer();
        String[] words = s.split("\\s+");

        for (String word : words) {
            sb.append(word);
        }
        return sb.toString();
    }
    /*
    Note:
    Make a StringBuffer object and check each for each character array that element should not be blank there should not be any whitespaces if 
    the condition is true append that element to StringBuffer object after that print StringBuffer object in which String doesn't contain any blank spaces.
    */

    // Method 2: Remove spaces using char array
    static String removeSpacesUsingCharArray(String s) {
        char[] c = s.toCharArray();
        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < c.length; i++) {
            if (c[i] != ' ' && c[i] != '\t') {
                sb.append(c[i]);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {

        String s = "Prepinsta is best";

        String result1 = removeSpacesUsingSplit(s);
        System.out.println("Using split(): " + result1);

        String result2 = removeSpacesUsingCharArray(s);
        System.out.println("Using char array: " + result2);
    }
}

/* OUTPUT:
Using split(): Prepinstaisbest
Using char array: Prepinstaisbest
*/
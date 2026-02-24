/*
Java program to toggle each character in a string
-If the letter os in uppercase we will convert it to lowecase and it is in uppercase we
 will convert it to lowecase.

Algorithm:
-Take String input from user and store in the variable “s” (in this case)
-Take another String variable s1 (in this case)
-Take a for loop i start from i=0 to i<s.length
-Take if part get one by one character from String using charAt() method and and check whether is it upper case using isUpperCase() and change upper case character to lower case and store it in s
-In else part change the variable from lower case to upper case and store it in s variable
 

*/

public class ToggleCase {

    // Method 1: Toggle case using ASCII logic
    static String toggleUsingASCII(String str1) {

        char[] str = str1.toCharArray();
        int i = 0;

        while (i < str.length) {
            if (str[i] >= 'a' && str[i] <= 'z') {
                str[i] = (char) (str[i] + 'A' - 'a');
            } else if (str[i] >= 'A' && str[i] <= 'Z') {
                str[i] = (char) (str[i] + 'a' - 'A');
            }
            i++;
        }
        return new String(str);
    }

    // Method 2: Toggle case using Character class
    static String toggleUsingCharacter(String s) {

        String result = "";

        for (int i = 0; i < s.length(); i++) {
            if (Character.isUpperCase(s.charAt(i))) {
                result = result + Character.toLowerCase(s.charAt(i));
            } else {
                result = result + Character.toUpperCase(s.charAt(i));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        //methoad 1.
        String s1 = "bHAGYshree";
        System.out.println("ASCII Method Output      : " + toggleUsingASCII(s1));
        
         //Methoad 2.
        String s2 = "BhagyaSHREE";
        System.out.println("Character Method Output  : " + toggleUsingCharacter(s2));
    }
}

/*OUTPUT:
ASCII Method Output      : BhagySHREE
Character Method Output  : bHAGYAshree
*/
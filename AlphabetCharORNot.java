/*
Here, in this section we will discuss the program to check whether the character is an Alphabet or not using java. 
A character will be an alphabet,  if and only if it is either in uppercase letter or in lowercase letter. In this article we will discuss whether a particular character entered by the user is an alphabet or not using java programming language.

*/

import java.util.Scanner;

public class AlphabetCharORNot {

    // Method 1: Using character range (a-z, A-Z)
    static boolean isAlphabetUsingRange(char ch) {
        if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
            return true;
        }
        return false;
    }

    // Method 2: Using ASCII values
    static boolean isAlphabetUsingASCII(char ch) {
        if ((ch >= 97 && ch <= 122) || (ch >= 65 && ch <= 90)) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        // Using Method 1
        if (isAlphabetUsingRange(ch)) {
            System.out.println("Using Range Method: " + ch + " is an Alphabet");
        } else {
            System.out.println("Using Range Method: " + ch + " is NOT an Alphabet");
        }

        // Using Method 2
        if (isAlphabetUsingASCII(ch)) {
            System.out.println("Using ASCII Method: " + ch + " is an Alphabet");
        } else {
            System.out.println("Using ASCII Method: " + ch + " is NOT an Alphabet");
        }

        sc.close();
    }
}

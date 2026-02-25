/*
--Reversing a Number using Recursion in Java:
  We are given a nymber and need to print the reverse of the given number.
  we will discuss the both recursion and non- recursion method find the reverse of the given input number.

method -1.
-Create a reverse(int n) a recursive function of void type.
-Base condition will be : if(n<10), then print(n) and return.
-Otherwise, print(n%10) and call function reverse(n/10)

method -2

(1) Initialize rev_num = 0
(2) Loop over the number till the while num > 0
- (a) Multiply the rev_num by 10 and add remainder of num divide by 10 to rev_num rev_num = rev_num*10 + num%10;
- (b) Divide num by 10
(3) Return rev_num

*/

public class RecursionReverseNum {

    // Method 1: Reverse using Recursion
    public static void reverseRecursive(int num) {
        if (num < 10) {
            System.out.print(num);
            return;
        }
        System.out.print(num % 10);
        reverseRecursive(num / 10);
    }

    // Method 2: Reverse using While Loop
    public static int reverseUsingLoop(int num) {
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }
        return rev;
    }

     public static void main(String[] args) {

        int num1 = 1099;
        System.out.print("Reversed using Recursion: ");
        reverseRecursive(num1);

        System.out.println(); // new line

        int num2 = 4562;
        System.out.println("Reversed using Loop: " + reverseUsingLoop(num2));
    }
    
}


package labs.lab5;
public class Main {
    /**
     * Given an array of value, check if the array is Palindrome.
     * The values in the array is in the range [1, 1000].
     *
     * Requirement: please use recursion to solve the problem.
     * You could write other helper method if needed
     *
     * Example 1: list [1,2,2,1] return true
     * Example 2: list[3,2] return false
     * @param array
     * @return
     */
    public static boolean isPalindrome(int[] array) {
        return helper(array, array.length);
    }

    private static boolean helper(int[] nums, int n) {
        if(n <= 1) {
            return true;
        }
        else if(nums[0] != nums[n - 1]) {
            return false;
        }
        else {
            int[] newnums = new int[n - 2];
            System.arraycopy(nums, 1, newnums, 0, n - 2);
            return helper(newnums, n - 2);
        }
    }
    /**
     * The Fibonacci numbers, commonly denoted F(n) form a sequence, called the
     Fibonacci sequence,
     * such that each number is the sum of the two preceding ones, starting from 0
     and 1. That is,
     *
     * F(0) = 0, F(1) = 1
     * F(n) = F(n - 1) + F(n - 2), for n > 1.
     *
     * Requirement: please use recursion to solve the problem.
     * You could write other helper method if needed
     *
     * @return F(n)
     * 0 <= n <= 40
     */
    public static int F(int n) {
        return Calc(n, 0, 1);
    }
    private static int Calc(int n, int a, int b) {
        if(n == 1) {
            return b;
        }
        else if(n == 0) {
            return a;
        }
        else {
            return Calc(n - 1, b, a + b);
        }
    }
}
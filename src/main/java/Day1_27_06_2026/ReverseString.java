package Day1_27_06_2026;

/**
 * Problem: Write a function that reverses a string. The input string is given as an array of characters s.
 * You must do this by modifying the input array in-place with O(1) extra memory.
 * Example 1:
 * Input: s = ["h","e","l","l","o"]
 * Output: ["o","l","l","e","h"]
 * Example 2:
 * Input: s = ["H","a","n","n","a","h"]
 * Output: ["h","a","n","n","a","H"]
 * Constraints:
 * 1 <= s.length <= 105
 *
 * s[i] is a printable ascii character..
 * Did I understand the problem statement : Yes
 *
 *    - what is the input ? - Array of String
 *     - what is the output ?  Reverse order of Array of string
 *     - what are the constraints  - 1 <= s.length <= 105
 * 2. Identify the test data
 *         - postive scenario {1,2,5,7,4}
 *         - negatie scenario {}, null,
 *         - edge case corner case {1,23,3}, {0,0,0}
 *
 * 3. Do I know to solve the question?
 *         - No
 *
 * 4 if not able to come up with approach
 *         - Taken a hint
 * 5 If you know to solve the problem

 * 6 Write Pseudo code
 *  - Create a function name reverse string with argument of char[] and s as string input
 *   - As this is two pointer solution so, first initialize it from left whose index is 0
 *   - Then check the last index of a string of array, where the index will be s.length-1
 *   - now create a while loop where we will be comparing the left index with right index.
 *   - now create temp varibale which store a character and will be equal to s[left]
 *   - now s[left] will be equals to s[right]
 *   - After this s[right] will be equals to temp value
 *   - Now increase the left indexes and decrease the right indexes
 * 7 give a manual dry run
 * 8 write the code always start with brute force then optimise
 * 9 Debug the solution and explain
 * 10 Measure Time and space complexity -> cost of missing this more
 */
public class ReverseString {
  public void reversestring(char [] s){
      int left = 0;
      int right = s.length-1;
      while(left<right){
          char temp = s[left];
          s[left] = s[right];
          s[right] = temp;
          left++;
          right--;
      }
  }

}

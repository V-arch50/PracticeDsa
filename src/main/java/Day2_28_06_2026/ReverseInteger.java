package Day2_28_06_2026;
/**
 * Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.
 * Assume the environment does not allow you to store 64-bit integers (signed or unsigned).
 * Example 1:
 * Input: x = 123
 * Output: 321
 * Example 2:
 * Input: x = -123
 * Output: -321
 * Example 3:
 * Input: x = 120
 * Output: 21
 * Constraints:
 * -231 <= x <= 231 - 1
 * All the integers in nums appear only once except for precisely one integer which appears two or more times.
 * Follow up:
 * How can we prove that at least one duplicate number must exist in nums?
 * Can you solve the problem in linear runtime complexity?
 *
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
 * 8 write the code always start with brute force then optimize
 *       public static int finddublicate(int [] nums){
 *         HashSet<Integer> seen = new HashSet<Integer>();
 *         for(int i = 0; i<nums.length;i++){
 *             if(seen.contains(nums[i])){
 *                 return nums[i];
 *             }else{
 *                 seen.add(nums[i]);
 *             }
 *         }
 *         return -1;
 *     }
 *      public static void main(String[] args) {
 *         int[] nums1 = {1,3,4,2,2};
 *         int[] nums2 = {3,1,3,4,2};
 *         int[] nums3 = {3,3,3,3,3};
 *         System.out.println(finddublicate(nums1));
 *         System.out.println(finddublicate(nums2));
 *         System.out.println(finddublicate(nums3));
 *     }
 * 9 Debug the solution and explain
 * 10 Measure Time and space complexity -> cost of missing this more
 */
public class ReverseInteger {

    public  int reverse(int x){
        int reversed = 0;

        while (x!=0){
            int lastdigit = x%10;
            if (reversed > Integer.MAX_VALUE / 10) return 0;
            if (reversed < Integer.MIN_VALUE/10) return 0;
            reversed = reversed *10 + lastdigit;
            x=x/10;
        }
        return reversed;
    }

}


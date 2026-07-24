package Day1_27_06_2026;

import java.util.HashSet;

/**
 * Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
 * There is only one repeated number in nums, return this repeated number.
 * You must solve the problem without modifying the array nums and using only constant extra space.
 * Example 1:
 * Input: nums = [1,3,4,2,2]
 * Output: 2
 * Example 2:
 * Input: nums = [3,1,3,4,2]
 * Output: 3
 * Example 3:
 * Input: nums = [3,3,3,3,3]
 * Output: 3
 * Constraints:
 * 1 <= n <= 105
 * nums.length == n + 1
 * 1 <= nums[i] <= n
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

public class DuplicateNumber {
//
//    /*public static int finddublicate(int [] nums){
//        HashSet<Integer> seen = new HashSet<Integer>();
//
//        for(int i = 0; i<nums.length;i++){
//            if(seen.contains(nums[i])){
//                return nums[i];
//            }else{
//                seen.add(nums[i]);
//            }
//        }
//        return -1;
//    }*/

    public int findDuplicate(int[] nums){
        int t =0;
        int h = 0;
        do {
            t = nums[t];
            h = nums[nums[h]];
        }while (t!=h);
        t=0;
        while(t!=h){
            t = nums[t];
            h=nums[h];
        }
        return t;
    }
}

//    public static void main(String[] args) {
//        int[] nums1 = {1,3,4,2,2};
//        int[] nums2 = {3,1,3,4,2};
//        int[] nums3 = {3,3,3,3,3};
//        System.out.println(findDuplicate(nums1));
//        System.out.println(findDuplicate(nums2));
//        System.out.println(findDuplicate(nums3));
//
//       /* int[] nums = {1,3,4,2,2};
//        System.out.println("They met at: " +DuplicateNumber.tortoisehare(nums));*/
//    }


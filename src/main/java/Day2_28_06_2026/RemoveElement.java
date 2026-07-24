package Day2_28_06_2026;
/**
 * Given an integer array nums and an integer val, remove all occurrences of val in nums in-place. The order of the elements may be changed. Then return the number of elements in nums which are not equal to val.
 * Consider the number of elements in nums which are not equal to val be k, to get accepted, you need to do the following things:
 * Change the array nums such that the first k elements of nums contain the elements which are not equal to val. The remaining elements of nums are not important as well as the size of nums.
 * Return k.
 * Custom Judge:
 * The judge will test your solution with the following code:
 *
 * int[] nums = [...]; // Input array
 * int val = ...; // Value to remove
 * int[] expectedNums = [...]; // The expected answer with correct length.
 *                             // It is sorted with no values equaling val.
 * int k = removeElement(nums, val); // Calls your implementation
 * assert k == expectedNums.length;
 * sort(nums, 0, k); // Sort the first k elements of nums
 * for (int i = 0; i < actualLength; i++) {
 *     assert nums[i] == expectedNums[i];
 * }
 * If all assertions pass, then your solution will be accepted.
 * Example 1:
 * Input: nums = [3,2,2,3], val = 3
 * Output: 2, nums = [2,2,_,_]
 * Explanation: Your function should return k = 2, with the first two elements of nums being 2.
 * It does not matter what you leave beyond the returned k (hence they are underscores).
 * Example 2:
 * Input: nums = [0,1,2,2,3,0,4,2], val = 2
 * Output: 5, nums = [0,1,4,0,3,_,_,_]
 * Explanation: Your function should return k = 5, with the first five elements of nums containing 0, 0, 1, 3, and 4.
 * Note that the five elements can be returned in any order.
 * It does not matter what you leave beyond the returned k (hence they are underscores).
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
public class RemoveElement {

    public int removeelement(int nums [], int val){
        int k = 0;
        for(int i = 0; i< nums.length; i++){
            if(nums[i]!=val){
                nums[k]=nums[i];
                k++;
            }
        }
        return k;
    }

    public static void main(String[] args) {
        RemoveElement re = new RemoveElement();
        int[] nums1 = {3,2,2,3};
        int k1 = re.removeelement(nums1, 3);
        System.out.println("k = " + k1);

        int[] nums2 = {0,1,2,2,3,0,4,2};
        int k2 = re.removeelement(nums2, 2);
        System.out.println("k = " + k2);
    }
}

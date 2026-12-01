package arrays;

import java.util.Arrays;

/**
 * Given an array nums containing n distinct numbers in the range [0, n], return the only number in the range that is missing from the array.
 * Example 1:
 * <p>
 * Input: nums = [3,0,1]
 * <p>
 * Output: 2
 * <p>
 * Explanation:
 * <p>
 * n = 3 since there are 3 numbers, so all numbers are in the range [0,3]. 2 is the missing number in the range since it does not appear in nums.
 * <p>
 * Example 2:
 * <p>
 * Input: nums = [0,1]
 * <p>
 * Output: 2
 * Explanation:
 * n = 2 since there are 2 numbers, so all numbers are in the range [0,2]. 2 is the missing number in the range since it does not appear in nums.
 * <p>
 * Example 3:
 * <p>
 * Input: nums = [9,6,4,2,3,5,7,0,1]
 * <p>
 * Output: 8
 * <p>
 * Explanation:
 * <p>
 * n = 9 since there are 9 numbers, so all numbers are in the range [0,9]. 8 is the missing number in the range since it does not appear in nums.
 * Constraints :
 * n == nums.length
 * 1 <= n <= 104
 * 0 <= nums[i] <= n
 * All the numbers of nums are unique.
 */
public class MissingNumber {

    public static void main(String[] args) {
       int[] nums = {9,6,4,2,3,5,7,0,1}; // 9 * (10) / 2 => 45 - 37 = 8
//        int[] nums = {3, 0, 1}; //  3 * (3+1)/2 = 6 - 4 = 2
//        findMissingNumberBruteForce(nums);
        System.out.println(findMissingNumber(nums));
    }

    /*
     * Recommended approach: use the expected sum of the complete range.
     *
     * If nums has n elements, its values should be all the integers from 0
     * through n. The sum of that complete range is n * (n + 1) / 2. Add the
     * values that are actually present and subtract that total from the
     * expected sum; the difference is the missing number.
     *
     * For example, nums = [3, 0, 1] has n = 3. The expected range sum is
     * 0 + 1 + 2 + 3 = 6, while the actual sum is 4 + 0. The difference, 2,
     * is the missing value.
     *
     * This approach takes O(n) time and O(1) extra space and does not modify
     * the input array. With the stated constraint n <= 10^4, the sum fits in
     * an int.
     *
     * If practicing the sorting approach below, sort the values, then compare
     * each value with its index. The first index whose value differs from the
     * index is missing; if every index matches, the missing value is n.
     * The current nested-loop sort takes O(n^2) time, and sorting changes the
     * input array. This method currently performs only the sort and does not
     * yet scan for or return the missing value.
     */
    public static int findMissingNumberBruteForce(int[] nums) {
//        sort the array in asc
        int temp = 0;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                if (nums[j] < nums[i]) {
                    temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(nums));
        return 0;
    }

    public static int findMissingNumber(int[] nums) {
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        return expectedSum - sum;
    }
}

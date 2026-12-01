package arrays;

import java.util.Arrays;

/**
 * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
 * <p>
 * Note that you must do this in-place without making a copy of the array.
 * <p>
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input: nums = [0,1,0,3,12]
 * Output: [1,3,12,0,0]
 * Example 2:
 * <p>
 * Input: nums = [0]
 * Output: [0]
 * <p>
 * <p>
 * Constraints:
 * <p>
 * 1 <= nums.length <= 104
 * -231 <= nums[i] <= 231 - 1
 * <p>
 * <p>
 * Follow up: Could you minimize the total number of operations done?
 */
public class MoveZerosToEnd {
    public static void main(String[] args) {
//        int[] nums = {0, 1, 0, 3, 12};
        int[] nums = {1,2};
        moveZeros(nums);
    }

    /*
     * Efficient approach: stable in-place compaction with two pointers.
     *
     * Keep a write index at the position where the next non-zero value
     * belongs. Scan the array from left to right with a read index. When
     * the read value is non-zero, move it to the write position if those
     * positions differ, put zero in the value's old position, and advance
     * the write index. If the positions are equal, leave the value as it
     * is and just advance the write index.
     *
     * Example: [0, 1, 0, 3, 12]
     * - Skip the zero at index 0.
     * - Move 1 into the first zero position: [1, 0, 0, 3, 12].
     * - Skip the zero at index 2.
     * - Move 3 into the next zero position: [1, 3, 0, 0, 12].
     * - Move 12 into the next zero position: [1, 3, 12, 0, 0].
     *
     * Because values are considered from left to right and each non-zero
     * is placed in order, their relative order is preserved. The array is
     * modified in place, so extra space is O(1); the scan takes O(n) time.
     * Skipping moves when read and write are equal avoids unnecessary
     * writes when the array has no zeros (or a non-zero is already in its
     * final position). No sorting or array copy is needed.
     */
    public static void moveZeros(int[] nums) {
        int write = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                if (i != write) {
                    nums[write] = nums[i];
                    nums[i] = 0;
                }
                write++;
            }

        }
        System.out.println(Arrays.toString(nums));

    }
}

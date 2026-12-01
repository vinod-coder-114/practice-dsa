package arrays;

import java.util.ArrayList;
import java.util.List;

/**
 * You are given a sorted unique integer array nums.
 *
 * A range [a,b] is the set of all integers from a to b (inclusive).
 *
 * Return the smallest sorted list of ranges that cover all the numbers in the array exactly. That is, each element of nums is covered by exactly one of the ranges, and there is no integer x such that x is in one of the ranges but not in nums.
 *
 * Each range [a,b] in the list should be output as:
 *
 * "a->b" if a != b
 * "a" if a == b
 *
 *
 * Example 1:
 *
 * Input: nums = [0,1,2,4,5,7]
 * Output: ["0->2","4->5","7"]
 * Explanation: The ranges are:
 * [0,2] --> "0->2"
 * [4,5] --> "4->5"
 * [7,7] --> "7"
 * Example 2:
 *
 * Input: nums = [0,2,3,4,6,8,9]
 * Output: ["0","2->4","6","8->9"]
 * Explanation: The ranges are:
 * [0,0] --> "0"
 * [2,4] --> "2->4"
 * [6,6] --> "6"
 * [8,9] --> "8->9"
 */
public class SummaryRanges {
    public static void main(String[] args) {
        int[] nums = {0,1,2,4,5,7};
        System.out.println(summaryRanges(nums));
    }

    /*
     * Approach:
     * 1. Keep startIndex as the beginning of the current range.
     * 2. Scan from left to right and compare each number with the previous number.
     * 3. As long as nums[i] is exactly one greater than nums[i - 1], the range
     *    continues, so only the end index changes logically.
     * 4. When the sequence breaks or the array ends, close the range starting at
     *    startIndex and ending at i - 1.
     * 5. Format that range as "a" for a singleton and "a->b" otherwise.
     *
     * Mistakes in the original logic:
     * - It added a result inside the continuous branch, which creates incorrect
     *   output such as separate entries for every number in a range.
     * - right and left were not being used as a clear range boundary pair.
     * - start was never updated correctly for the next range.
     * - The loop did not process a final range after the last element.
     * - The range should be closed at a break or at the end of the array, not
     *   while every adjacent pair is being checked.
     */
    public static List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int startIndex = 0;

        for (int i = 1; i <= nums.length; i++) {
            boolean rangeEnds = i == nums.length
                    || nums[i - 1] == Integer.MAX_VALUE
                    || nums[i] != nums[i - 1] + 1;
            System.out.println(rangeEnds);

            if (rangeEnds) {
                int endIndex = i - 1;
                if (startIndex == endIndex) {
                    result.add(String.valueOf(nums[startIndex]));
                } else {
                    result.add(nums[startIndex] + "->" + nums[endIndex]);
                }
                startIndex = i;
            }
        }

        return result;
    }
}

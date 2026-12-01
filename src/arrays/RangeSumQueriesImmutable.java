package arrays;

import java.util.Arrays;

/**
 * Given an integer array nums, handle multiple queries of the following type:
 * <p>
 * Calculate the sum of the elements of nums between indices left and right inclusive where left <= right.
 * Implement the NumArray class:
 * <p>
 * NumArray(int[] nums) Initializes the object with the integer array nums.
 * int sumRange(int left, int right) Returns the sum of the elements of nums between indices left and right inclusive (i.e. nums[left] + nums[left + 1] + ... + nums[right]).
 * <p>
 * <p>
 * Example 1:
 * <p>
 * Input
 * ["NumArray", "sumRange", "sumRange", "sumRange"]
 * [[[-2, 0, 3, -5, 2, -1]], [0, 2], [2, 5], [0, 5]]
 * Output
 * [null, 1, -1, -3]
 * <p>
 * Explanation
 * NumArray numArray = new NumArray([-2, 0, 3, -5, 2, -1]);
 * numArray.sumRange(0, 2); // return (-2) + 0 + 3 = 1
 * numArray.sumRange(2, 5); // return 3 + (-5) + 2 + (-1) = -1
 * numArray.sumRange(0, 5); // return (-2) + 0 + 3 + (-5) + 2 + (-1) = -3
 * <p>
 * <p>
 * Constraints:
 * <p>
 * 1 <= nums.length <= 104
 * -105 <= nums[i] <= 105
 * 0 <= left <= right < nums.length
 * At most 104 calls will be made to sumRange.
 */
public class RangeSumQueriesImmutable {

    /*
     * Problem:
     * The array does not change, but we may be asked many times to find the
     * sum from index left through index right, including both endpoints.
     * Calculating every query by looping from left to right can take O(n) per
     * query, which repeats work when there are many queries.
     *
     * Efficient approach: prefix sums.
     * Before answering queries, build a prefix-sum array where prefix[i]
     * stores the sum of the first i values of nums. In other words,
     * prefix[0] is 0, and prefix[i + 1] = prefix[i] + nums[i].
     *
     * A range sum is then:
     *     sum(left, right) = prefix[right + 1] - prefix[left]
     * The prefix through right contains the wanted range and everything
     * before it; subtracting the prefix before left removes those unwanted
     * earlier values.
     *
     * Example: nums = [-2, 0, 3, -5, 2, -1]
     * The prefix sums are [0, -2, -2, 1, -4, -2, -3].
     * For the inclusive range [2, 5], calculate
     * prefix[6] - prefix[2] = -3 - (-2) = -1.
     *
     * Build the prefix sums once in O(n) time and O(n) extra space. Each
     * sumRange query then takes O(1) time. Since nums is immutable for this
     * problem, the prefix sums remain valid for every query. (If values could
     * change, this precomputation would need to be updated or replaced by a
     * data structure designed for updates.)
     */

    public static void main(String[] args) {
        int[] nums = {2,1,4,7};
        System.out.println(Arrays.toString(buildPrefixes(nums)));
    }

    public static long[] buildPrefixes(int[] nums) {
        long[] prefix = new long[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i+1] = prefix[i] + nums[i];
        }

        return prefix;
    }
}

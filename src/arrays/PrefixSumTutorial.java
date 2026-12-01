package arrays;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

/**
 * Prefix sums let us reuse sums we've already calculated instead of adding
 * the same array elements repeatedly.
 *
 * <p>Imagine nums = [2, 4, 1, 7]. Define prefix so that prefix[i] is the sum
 * of the first i values. The extra initial zero makes the indexing consistent:
 *
 * <pre>
 * nums:   [2, 4, 1, 7]
 * prefix: [0, 2, 6, 7, 14]
 * index:   0  1  2  3   4
 * </pre>
 *
 * <p>Each next prefix value is calculated from the previous one:
 * prefix[i + 1] = prefix[i] + nums[i].
 *
 * <p>Use {@code long} for prefix values when sums might exceed the range of
 * {@code int}, even if individual array values fit in an int.
 */
public class PrefixSumTutorial {

    /**
     * Builds prefix sums where prefix[i] is the sum of nums[0] through
     * nums[i - 1]. Therefore prefix[0] is 0 and the result has length n + 1.
     *
     * <p>Example:
     * nums   = [2, 4, 1, 7]
     * prefix = [0, 2, 6, 7, 14]
     */
    public static long[] buildPrefixSums(int[] nums) {
        long[] prefix = new long[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        return prefix;
    }

    /**
     * Example 1: Sum a contiguous range in O(1) after prefix sums are built.
     *
     * <p>For an inclusive range [left, right], subtract the sum before left
     * from the sum through right:
     * prefix[right + 1] - prefix[left].
     *
     * <p>With nums = [2, 4, 1, 7], the sum from index 1 through 3 is
     * prefix[4] - prefix[1] = 14 - 2 = 12, which is 4 + 1 + 7.
     */
    public static long rangeSum(long[] prefix, int left, int right) {
        return prefix[right + 1] - prefix[left];
    }

    /**
     * Example 2: Count contiguous subarrays whose sum equals target.
     *
     * <p>For each running prefix sum currentPrefix, a previous prefix equal
     * to currentPrefix - target means the values between those two prefix
     * positions add up to target.
     *
     * <p>For nums = [1, 1, 1] and target = 2:
     * <ul>
     *     <li>After the first two values, currentPrefix is 2. The earlier
     *     prefix 0 gives the subarray [1, 1].</li>
     *     <li>After the third value, currentPrefix is 3. The earlier prefix
     *     1 gives another [1, 1].</li>
     * </ul>
     * So the answer is 2.
     *
     * <p>The map stores how many times each prefix sum has occurred, not just
     * whether it occurred. This matters when prefix sums repeat (for example
     * when values are zero or negative). Initialize sum 0 with frequency 1
     * to count subarrays that start at index 0.
     *
     * <p>Time: O(n) average, space: O(n).
     */
    public static long countSubarraysWithSum(int[] nums, long target) {
        Map<Long, Integer> prefixFrequencies = new HashMap<>();
        prefixFrequencies.put(0L, 1);

        long currentPrefix = 0;
        long count = 0;

        for (int value : nums) {
            currentPrefix += value; // 1, 2, 3
            long neededPrefix = currentPrefix - target; // -1, 0, 1

            count += prefixFrequencies.getOrDefault(neededPrefix, 0); // -1, 0, 1
            prefixFrequencies.put(currentPrefix,
                    prefixFrequencies.getOrDefault(currentPrefix, 0) + 1); // {1, 1}, {2,1}
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {2, 4, 1, 7};
        long[] prefix = buildPrefixSums(nums);
        System.out.println("nums: " + Arrays.toString(nums));
        System.out.println("prefix sums: " + Arrays.toString(prefix));
        System.out.println("sum from index 1 to 3: "
                + rangeSum(prefix, 1, 3));

        int[] values = {1, 1, 1};
        System.out.println("subarrays with sum 2: "
                + countSubarraysWithSum(values, 2));
    }
}

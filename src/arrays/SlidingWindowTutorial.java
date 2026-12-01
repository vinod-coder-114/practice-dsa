package arrays;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Sliding-window problems repeatedly expand one side of a range and contract
 * the other side. Most solutions avoid rebuilding the whole range for every
 * possible start index.
 * <p>
 * Fixed-window pattern:
 * 1. Process the first window.
 * 2. Add the next value on the right.
 * 3. Remove the value on the left.
 * <p>
 * Variable-window pattern:
 * 1. Expand the right boundary.
 * 2. While the window violates the constraint, move the left boundary.
 * 3. Update the answer using the valid window.
 */
public class SlidingWindowTutorial {

    /**
     * Problem 1: Maximum sum of a subarray with exactly k elements.
     * <p>
     * Example: nums = [2, 1, 5, 1, 3, 2], k = 3
     * The subarray [5, 1, 3] has the maximum sum 9.
     */
    public static int maximumSumSubarray(int[] nums, int k) {
        if (nums == null || nums.length < k || k <= 0) {
            return -1;
        }

        int windowSum = 0;
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maximumSum = windowSum;
        for (int right = k; right < nums.length; right++) {
            windowSum += nums[right];
            windowSum -= nums[right - k];
            maximumSum = Math.max(maximumSum, windowSum);
        }

        return maximumSum;
    }

    /**
     * Problem 2: Return true if a duplicate is within k positions.
     * <p>
     * The set represents only indices in [i - k, i].
     * It discards values that can no longer form a valid pair.
     */
    public static boolean containsDuplicateWithinDistance(int[] nums, int k) {
        if (nums == null || nums.length < 2 || k <= 0) {
            return false;
        }

        Set<Integer> window = new HashSet<Integer>();

        for (int i = 0; i < nums.length; i++) {
            if (window.contains(nums[i])) {
                return true;
            }

            window.add(nums[i]);

            if (i >= k) {
                window.remove(nums[i - k]);
            }
        }

        return false;
    }

    /**
     * Problem 3: Find the length of the longest substring without repeating
     * characters.
     * <p>
     * Example: s = "abcabcbb" -> 3 ("abc")
     * Example: s = "bbbbb" -> 1 ("b")
     * Example: s = "pwwkew" -> 3 ("wke")
     */
    public static int longestSubstringWithoutRepeatingCharacters(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        Map<Character, Integer> lastIndex = new HashMap<Character, Integer>();
        int left = 0;
        int longest = 0;

        for (int right = 0; right < s.length(); right++) {
            char current = s.charAt(right);

            if (lastIndex.containsKey(current)) {
                left = Math.max(left, lastIndex.get(current) + 1);
            }

            lastIndex.put(current, right);
            longest = Math.max(longest, right - left + 1);
        }

        return longest;
    }

    public static void main(String[] args) {
        int[] nums = {2, 1, 5, 1, 3, 2};
        System.out.println("Maximum sum, k = 3: " +
                maximumSumSubarray(nums, 3));

        System.out.println("Duplicate within distance 3: " +
                containsDuplicateWithinDistance(new int[]{1, 2, 3, 1}, 3));

        System.out.println("Longest unique substring length: " +
                longestSubstringWithoutRepeatingCharacters("abcabcbb"));
    }
}

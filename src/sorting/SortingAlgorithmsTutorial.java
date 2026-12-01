package sorting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * A practical guide to the most common sorting algorithms.
 *
 * <p>Sorting algorithms fall into two broad groups:
 * <ul>
 *     <li>Comparison sorts compare values. Their general lower bound is
 *     O(n log n) for the worst case when they sort by comparisons alone.</li>
 *     <li>Non-comparison sorts use assumptions about the values (for example,
 *     a small integer range), so they can sometimes run in O(n).</li>
 * </ul>
 *
 * <p>In the descriptions below, "stable" means equal values keep their
 * original relative order. "In place" means the algorithm uses only a small
 * amount of extra storage rather than another array proportional to the input.
 * The n in a complexity is the number of values.
 *
 * <p>All methods in this class sort the supplied array in place unless stated
 * otherwise. They are teaching examples, not replacements for Java's library
 * sorting methods in production code.
 *
 * <p>Example input: [5, 1, 4, 2, 8]
 * <p>Sorted result: [1, 2, 4, 5, 8]
 */
public class SortingAlgorithmsTutorial {

    /**
     * Bubble sort repeatedly compares neighboring values and swaps them when
     * they are in the wrong order. After each full pass, the largest remaining
     * value has "bubbled" to the right end.
     *
     * <p>Example: [5, 1, 4, 2]
     * <ul>
     *     <li>Pass 1: compare 5/1, 5/4, 5/2 -> [1, 4, 2, 5]</li>
     *     <li>Pass 2: compare 1/4, 4/2 -> [1, 2, 4, 5]</li>
     *     <li>Pass 3: no swaps, so stop early</li>
     * </ul>
     *
     * <p>Time: best O(n) with the early-stop check; average/worst O(n^2).
     * Space: O(1). Stable: yes.
     */
    public static void bubbleSort(int[] values) {
        if (values == null) {
            return;
        }

        for (int end = values.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (values[i] > values[i + 1]) {
                    swap(values, i, i + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * Selection sort finds the smallest value in the unsorted suffix and puts
     * it at the next output position.
     *
     * <p>Example: [5, 1, 4, 2]
     * <ul>
     *     <li>Find minimum 1 and swap into index 0: [1, 5, 4, 2]</li>
     *     <li>Find minimum 2 in the suffix and swap into index 1:
     *     [1, 2, 4, 5]</li>
     * </ul>
     *
     * <p>Time: best/average/worst O(n^2). Space: O(1). Stable: no.
     * It performs only O(n) swaps, which can matter when writes are costly.
     */
    public static void selectionSort(int[] values) {
        if (values == null) {
            return;
        }

        for (int start = 0; start < values.length - 1; start++) {
            int minimumIndex = start;
            for (int i = start + 1; i < values.length; i++) {
                if (values[i] < values[minimumIndex]) {
                    minimumIndex = i;
                }
            }
            swap(values, start, minimumIndex);
        }
    }

    /**
     * Insertion sort grows a sorted prefix. Each new value is shifted left
     * until it reaches its position, much like arranging cards in your hand.
     *
     * <p>Example: [5, 1, 4, 2]
     * <ul>
     *     <li>Insert 1 before 5: [1, 5, 4, 2]</li>
     *     <li>Insert 4 between 1 and 5: [1, 4, 5, 2]</li>
     *     <li>Insert 2 between 1 and 4: [1, 2, 4, 5]</li>
     * </ul>
     *
     * <p>Time: best O(n) on an already sorted array; average/worst O(n^2).
     * Space: O(1). Stable: yes. It is effective for small or nearly sorted
     * arrays and is often used inside more advanced sorting algorithms.
     */
    public static void insertionSort(int[] values) {
        if (values == null) {
            return;
        }

        for (int i = 1; i < values.length; i++) {
            int current = values[i];
            int position = i - 1;
            while (position >= 0 && values[position] > current) {
                values[position + 1] = values[position];
                position--;
            }
            values[position + 1] = current;
        }
    }

    /**
     * Shell sort is insertion sort with a changing gap. It first compares
     * values far apart, then progressively reduces the gap until it is 1.
     * The final pass is insertion sort, but the earlier passes usually leave
     * the values nearly ordered.
     *
     * <p>Example gaps for 8 values: 4, 2, 1.
     *
     * <p>Time depends on the chosen gap sequence; with this simple halving
     * sequence, the worst case is O(n^2). Space: O(1). Stable: no.
     * It is simple and in-place, but merge sort or quicksort is usually a
     * better general-purpose choice for large inputs.
     */
    public static void shellSort(int[] values) {
        if (values == null) {
            return;
        }

        for (int gap = values.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < values.length; i++) {
                int current = values[i];
                int position = i;
                while (position >= gap
                        && values[position - gap] > current) {
                    values[position] = values[position - gap];
                    position -= gap;
                }
                values[position] = current;
            }
        }
    }

    /**
     * Merge sort divides the array into halves, sorts both halves, then merges
     * the sorted halves. During a merge, choose the smaller of the two front
     * values and append it to the result.
     *
     * <p>Example: [5, 1, 4, 2]
     * <ul>
     *     <li>Split into [5, 1] and [4, 2]</li>
     *     <li>Sort each half into [1, 5] and [2, 4]</li>
     *     <li>Merge to [1, 2, 4, 5]</li>
     * </ul>
     *
     * <p>Time: O(n log n) in all cases. Extra space: O(n).
     * Stable: yes. The predictable runtime and stability make it useful when
     * worst-case performance matters, at the cost of extra memory.
     */
    public static void mergeSort(int[] values) {
        if (values == null || values.length < 2) {
            return;
        }

        int[] temporary = new int[values.length];
        mergeSort(values, temporary, 0, values.length - 1);
    }

    private static void mergeSort(int[] values, int[] temporary,
                                  int left, int right) {
        if (left >= right) {
            return;
        }

        int middle = left + (right - left) / 2;
        mergeSort(values, temporary, left, middle);
        mergeSort(values, temporary, middle + 1, right);
        merge(values, temporary, left, middle, right);
    }

    private static void merge(int[] values, int[] temporary,
                              int left, int middle, int right) {
        int first = left;
        int second = middle + 1;
        int output = left;

        while (first <= middle && second <= right) {
            if (values[first] <= values[second]) {
                temporary[output++] = values[first++];
            } else {
                temporary[output++] = values[second++];
            }
        }
        while (first <= middle) {
            temporary[output++] = values[first++];
        }
        while (second <= right) {
            temporary[output++] = values[second++];
        }
        for (int i = left; i <= right; i++) {
            values[i] = temporary[i];
        }
    }

    /**
     * Quicksort partitions a range around a pivot: values smaller than the
     * pivot go to its left, larger values to its right, and equal values stay
     * in the middle. It then sorts the two outer ranges.
     *
     * <p>Example: [5, 1, 4, 2], pivot 4
     * <ul>
     *     <li>Partition into values less than 4, equal to 4, and greater than
     *     4: [1, 2] | [4] | [5]</li>
     *     <li>Sort the left and right groups; result: [1, 2, 4, 5]</li>
     * </ul>
     *
     * <p>Time: average O(n log n), worst O(n^2). Stack space: average
     * O(log n), worst O(n). Stable: no. This three-way partition handles
     * repeated values well. The deterministic pivot is for teaching; input
     * arrangements can still produce a poor worst-case partition.
     */
    public static void quickSort(int[] values) {
        if (values != null && values.length > 1) {
            quickSort(values, 0, values.length - 1);
        }
    }

    private static void quickSort(int[] values, int low, int high) {
        if (low >= high) {
            return;
        }

        int pivot = values[low + (high - low) / 2];
        int less = low;
        int current = low;
        int greater = high;

        while (current <= greater) {
            if (values[current] < pivot) {
                swap(values, less++, current++);
            } else if (values[current] > pivot) {
                swap(values, current, greater--);
            } else {
                current++;
            }
        }

        quickSort(values, low, less - 1);
        quickSort(values, greater + 1, high);
    }

    /**
     * Heapsort first arranges the array as a max-heap, where every parent is
     * at least as large as its children. The maximum is at the root; swap it
     * to the end, shrink the heap, and restore the heap property.
     *
     * <p>Example: max-heap root 8 is swapped to the last position. Repeating
     * this places values in ascending order from right to left.
     *
     * <p>Time: O(n log n) in all cases. Space: O(1). Stable: no.
     * It provides a guaranteed bound without an auxiliary array, though it
     * often has less favorable cache behavior than quicksort.
     */
    public static void heapSort(int[] values) {
        if (values == null) {
            return;
        }

        int length = values.length;
        for (int root = length / 2 - 1; root >= 0; root--) {
            siftDown(values, length, root);
        }

        for (int end = length - 1; end > 0; end--) {
            swap(values, 0, end);
            siftDown(values, end, 0);
        }
    }

    private static void siftDown(int[] values, int heapSize, int root) {
        int largest = root;
        int leftChild = 2 * root + 1;
        int rightChild = 2 * root + 2;

        if (leftChild < heapSize && values[leftChild] > values[largest]) {
            largest = leftChild;
        }
        if (rightChild < heapSize && values[rightChild] > values[largest]) {
            largest = rightChild;
        }
        if (largest != root) {
            swap(values, root, largest);
            siftDown(values, heapSize, largest);
        }
    }

    /**
     * Counting sort counts how many times each possible value occurs, then
     * writes each value back the appropriate number of times.
     *
     * <p>Example: [4, 2, 2, 1] has counts 1->1, 2->2, 3->0, 4->1, producing
     * [1, 2, 2, 4].
     *
     * <p>This implementation accepts non-negative integers only.
     * Time/space: O(n + m), where m is the largest value plus one.
     * Stable: this in-place counting version is not stable. It can be
     * excellent for a small value range, but wasteful when values are huge.
     */
    public static void countingSortNonNegative(int[] values) {
        if (values == null || values.length < 2) {
            return;
        }

        int maximum = 0;
        for (int value : values) {
            if (value < 0) {
                throw new IllegalArgumentException(
                        "Counting sort requires non-negative values");
            }
            maximum = Math.max(maximum, value);
        }
        if (maximum == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Value range is too large");
        }

        int[] counts = new int[maximum + 1];
        for (int value : values) {
            counts[value]++;
        }

        int index = 0;
        for (int value = 0; value < counts.length; value++) {
            while (counts[value]-- > 0) {
                values[index++] = value;
            }
        }
    }

    /**
     * Radix sort orders non-negative integers one digit at a time, starting
     * with the least significant digit. Each digit pass must be stable so the
     * ordering established by earlier passes is preserved.
     *
     * <p>Example: [170, 45, 75, 90]
     * <ul>
     *     <li>Ones digit pass: [170, 90, 45, 75]</li>
     * <li>Tens digit pass: [45, 170, 75, 90]</li>
     * <li>Hundreds digit pass: [45, 75, 90, 170]</li>
     * </ul>
     *
     * <p>Time: O(d(n + b)), where d is the number of digits and b is the base
     * (10 here). Extra space: O(n + b). Stable: yes.
     * This implementation accepts non-negative integers only.
     */
    public static void radixSortNonNegative(int[] values) {
        if (values == null || values.length < 2) {
            return;
        }

        int maximum = 0;
        for (int value : values) {
            if (value < 0) {
                throw new IllegalArgumentException(
                        "Radix sort requires non-negative values");
            }
            maximum = Math.max(maximum, value);
        }

        int[] output = new int[values.length];
        for (long place = 1; maximum / place > 0; place *= 10) {
            int[] counts = new int[10];
            for (int value : values) {
                int digit = (int) ((value / place) % 10);
                counts[digit]++;
            }
            for (int i = 1; i < counts.length; i++) {
                counts[i] += counts[i - 1];
            }
            for (int i = values.length - 1; i >= 0; i--) {
                int digit = (int) ((values[i] / place) % 10);
                output[--counts[digit]] = values[i];
            }
            System.arraycopy(output, 0, values, 0, values.length);
        }
    }

    /**
     * Bucket sort distributes values across buckets, sorts each bucket, then
     * concatenates them. It works especially well when values are spread
     * fairly evenly across a known range.
     *
     * <p>This example accepts values in [0, 1). Each bucket is sorted with
     * insertion sort.
     *
     * <p>For n values and a good distribution, average time is O(n), but the
     * worst case is O(n^2) if most values land in one bucket. Space: O(n).
     * Stability depends on how buckets are sorted and combined.
     */
    public static void bucketSortUnitInterval(double[] values) {
        if (values == null || values.length < 2) {
            return;
        }

        List<List<Double>> buckets = new ArrayList<List<Double>>();
        for (int i = 0; i < values.length; i++) {
            buckets.add(new ArrayList<Double>());
        }

        for (double value : values) {
            if (value < 0.0 || value >= 1.0) {
                throw new IllegalArgumentException(
                        "Bucket sort requires values in [0, 1)");
            }
            int bucketIndex = (int) (value * values.length);
            buckets.get(bucketIndex).add(value);
        }

        int output = 0;
        for (List<Double> bucket : buckets) {
            for (int i = 1; i < bucket.size(); i++) {
                double current = bucket.get(i);
                int position = i - 1;
                while (position >= 0 && bucket.get(position) > current) {
                    bucket.set(position + 1, bucket.get(position));
                    position--;
                }
                bucket.set(position + 1, current);
            }
            for (double value : bucket) {
                values[output++] = value;
            }
        }
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }

    /**
     * Main-method examples for running the algorithms. Java library sorts
     * should normally be preferred in application code:
     * Arrays.sort(int[]) sorts primitive arrays; Arrays.sort(T[]) and
     * Collections.sort(...) are stable for object elements in Java 8.
     */
    public static void main(String[] args) {
        int[] sample = {5, 1, 4, 2, 8};

        int[] bubble = sample.clone();
        bubbleSort(bubble);
        System.out.println("Bubble:      " + Arrays.toString(bubble));

        int[] selection = sample.clone();
        selectionSort(selection);
        System.out.println("Selection:   " + Arrays.toString(selection));

        int[] insertion = sample.clone();
        insertionSort(insertion);
        System.out.println("Insertion:   " + Arrays.toString(insertion));

        int[] shell = sample.clone();
        shellSort(shell);
        System.out.println("Shell:       " + Arrays.toString(shell));

        int[] merge = sample.clone();
        mergeSort(merge);
        System.out.println("Merge:       " + Arrays.toString(merge));

        int[] quick = sample.clone();
        quickSort(quick);
        System.out.println("Quick:       " + Arrays.toString(quick));

        int[] heap = sample.clone();
        heapSort(heap);
        System.out.println("Heap:        " + Arrays.toString(heap));

        int[] counting = {4, 2, 2, 1};
        countingSortNonNegative(counting);
        System.out.println("Counting:    " + Arrays.toString(counting));

        int[] radix = {170, 45, 75, 90, 802, 24, 2, 66};
        radixSortNonNegative(radix);
        System.out.println("Radix:       " + Arrays.toString(radix));

        double[] bucket = {0.42, 0.32, 0.23, 0.52, 0.25, 0.47, 0.51};
        bucketSortUnitInterval(bucket);
        System.out.println("Bucket:      " + Arrays.toString(bucket));

        int[] library = sample.clone();
        Arrays.sort(library);
        System.out.println("Arrays.sort: " + Arrays.toString(library));
    }
}

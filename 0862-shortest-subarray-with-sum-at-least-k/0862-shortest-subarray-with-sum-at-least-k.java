import java.util.ArrayDeque;
import java.util.Deque;

class Solution {

    public int shortestSubarray(int[] nums, int k) {

        int n = nums.length;

        long[] prefix = new long[n + 1];

        // Step 1: Calculate prefix sums.

        for (int i = 0; i < n; i++) {

            prefix[i + 1] = prefix[i] + nums[i];
        }

        Deque<Integer> deque = new ArrayDeque<>();

        int minimumLength = n + 1;

        // Step 2: Process every prefix index.

        for (int i = 0; i <= n; i++) {

            // Step 3: Remove valid starting indices.

            while (!deque.isEmpty() &&
                   prefix[i] - prefix[deque.peekFirst()] >= k) {

                int startIndex = deque.pollFirst();

                int length = i - startIndex;

                minimumLength = Math.min(
                    minimumLength,
                    length
                );
            }

            // Step 4: Remove dominated prefix indices.

            while (!deque.isEmpty() &&
                   prefix[i] <= prefix[deque.peekLast()]) {

                deque.pollLast();
            }

            // Step 5: Insert current prefix index.

            deque.offerLast(i);
        }

        if (minimumLength == n + 1) {
            return -1;
        }

        return minimumLength;
    }
}
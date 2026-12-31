import java.util.ArrayDeque;
import java.util.Deque;

class Solution {

    public int constrainedSubsetSum(int[] nums, int k) {

        int n = nums.length;

        int[] dp = new int[n];

        Deque<Integer> deque = new ArrayDeque<>();

        int maximumSum = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {

            // Step 1: Remove expired indices.

            while (!deque.isEmpty() &&
                   deque.peekFirst() < i - k) {

                deque.pollFirst();
            }

            // Step 2: Calculate current DP value.

            int maximumPrevious = 0;

            if (!deque.isEmpty()) {

                maximumPrevious = Math.max(
                    0,
                    dp[deque.peekFirst()]
                );
            }

            dp[i] = nums[i] + maximumPrevious;

            // Update global answer.

            maximumSum = Math.max(
                maximumSum,
                dp[i]
            );

            // Step 3: Remove dominated DP values.

            while (!deque.isEmpty() &&
                   dp[deque.peekLast()] <= dp[i]) {

                deque.pollLast();
            }

            // Insert current index.

            deque.offerLast(i);
        }

        return maximumSum;
    }
}
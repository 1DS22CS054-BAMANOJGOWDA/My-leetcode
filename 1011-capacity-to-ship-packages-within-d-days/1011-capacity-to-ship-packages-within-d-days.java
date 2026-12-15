
class Solution {

    public int shipWithinDays(int[] weights, int days) {

        int maxWeight = 0;

        int totalWeight = 0;

        for (int weight : weights) {

            maxWeight = Math.max(maxWeight, weight);

            totalWeight += weight;
        }

        int left = maxWeight;

        int right = totalWeight;

        int answer = totalWeight;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            int requiredDays = findRequiredDays(weights, mid);

            if (requiredDays <= days) {

                answer = mid;

                right = mid - 1;

            } else {

                left = mid + 1;
            }
        }

        return answer;
    }

    private int findRequiredDays(int[] weights, int capacity) {

        int requiredDays = 1;

        int currentLoad = 0;

        for (int weight : weights) {

            if (currentLoad + weight > capacity) {

                requiredDays++;

                currentLoad = weight;

            } else {

                currentLoad += weight;
            }
        }

        return requiredDays;
    }
}

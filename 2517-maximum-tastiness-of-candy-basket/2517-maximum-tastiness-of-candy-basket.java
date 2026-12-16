class Solution {
    public int maximumTastiness(int[] price, int k) {

        Arrays.sort(price);

        int n = price.length;

        int left = 0;

        int right = price[n - 1] - price[0];

        int answer = 0;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            int candies = countCandies(price, mid);

            if (candies >= k) {

                answer = mid;

                left = mid + 1;

            } else {

                right = mid - 1;
            }
        }

        return answer;
    }

    private int countCandies(int[] price, int minDifference) {

        int candies = 1;

        int lastPrice = price[0];

        for (int i = 1; i < price.length; i++) {

            int difference = price[i] - lastPrice;

            if (difference >= minDifference) {

                candies++;

                lastPrice = price[i];
            }
        }

        return candies;
    }
}
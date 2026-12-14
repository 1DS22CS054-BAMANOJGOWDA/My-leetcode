
class Solution {

    public int minEatingSpeed(int[] piles, int h) {

        int maxPile = 0;

        for (int pile : piles) {

            maxPile = Math.max(maxPile, pile);
        }

        int left = 1;

        int right = maxPile;

        int answer = maxPile;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (canFinish(piles, mid, h)) {

                answer = mid;

                right = mid - 1;

            } else {

                left = mid + 1;
            }
        }

        return answer;
    }

    private boolean canFinish(int[] piles, int speed, int h) {

        long totalHours = 0;

        for (int pile : piles) {

            long hours = ((long) pile + speed - 1) / speed;

            totalHours += hours;

            if (totalHours > h) {

                return false;
            }
        }

        return true;
    }
}

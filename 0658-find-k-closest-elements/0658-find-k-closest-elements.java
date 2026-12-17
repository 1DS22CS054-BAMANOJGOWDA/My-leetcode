class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;

        int left = 0;

        int right = n - k;

        while (left < right) {

            int mid = left + (right - left) / 2;

            int leftDistance = x - arr[mid];

            int rightDistance = arr[mid + k] - x;

            if (leftDistance > rightDistance) {

                left = mid + 1;

            } else {

                right = mid;
            }
        }

        List<Integer> answer = new ArrayList<>();

        for (int i = left; i < left + k; i++) {

            answer.add(arr[i]);
        }

        return answer;
    }
}
class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Long, Integer> map = new HashMap<>();

        
        map.put(0L, -1);

        long prefixSum = 0;

        long divisor = Math.abs((long) k);

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];

            long remainder;

            if (divisor == 0) {
                remainder = prefixSum;
            } else {
                remainder = prefixSum % divisor;
            }

            if (map.containsKey(remainder)) {

                int previousIndex = map.get(remainder);

                if (i - previousIndex >= 2) {
                    return true;
                }

            } else {

                
                map.put(remainder, i);
            }
        }

        return false;
    }
}
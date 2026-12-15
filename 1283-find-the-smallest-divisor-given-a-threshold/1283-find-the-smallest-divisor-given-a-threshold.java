class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int max = 0;
        for(int num : nums){
            max = Math.max(max,num);
        }
        int left = 1;
        int right = max;
        int ans = max;
        while(left <= right){
            int mid = left + (right-left)/2;
            if(isvalid(nums,threshold,mid)){
                ans = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return ans;
    }
    private boolean isvalid(int[] nums,int threshold,int mid){
        long sum = 0;
        for(int num : nums){
            long value = ((long) num+mid-1) / mid;
            sum += value;
            if(sum > threshold){
                return false;
            }
        }
        return true;
    }
}
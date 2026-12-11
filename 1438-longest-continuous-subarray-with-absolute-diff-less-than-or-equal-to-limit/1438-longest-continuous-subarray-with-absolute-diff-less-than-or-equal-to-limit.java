class Solution {
    public int longestSubarray(int[] nums, int limit) {
        int n = nums.length;
        Deque<Integer> maxdeque = new ArrayDeque<>();
        Deque<Integer> mindeque = new ArrayDeque<>();
        int maxlength = 0;
        int left = 0;
        for(int right=0;right<n;right++){
            while(!maxdeque.isEmpty() && nums[maxdeque.peekLast()] <= nums[right]){
                maxdeque.pollLast();
            }
            maxdeque.offerLast(right);
            while(!mindeque.isEmpty() && nums[mindeque.peekLast()] >= nums[right]){
                mindeque.pollLast();
            }
            mindeque.offerLast(right);
            while((long) nums[maxdeque.peekFirst()] - nums[mindeque.peekFirst()] > limit){
                if(maxdeque.peekFirst() == left){
                    maxdeque.pollFirst();
                }
                if(mindeque.peekFirst() == left){
                    mindeque.pollFirst();
                }
                left++;
            }
            maxlength = Math.max(maxlength,right-left+1);
        } 
        return maxlength;
    }
}
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        // int n = nums.length;
        // int[] target = new int[n-k+1];
        // for(int i=0;i<=n-k;i++){
        //     int max = nums[i];
        //     for(int j=i;j<k+i;j++){
        //         max = Math.max(max, nums[j]);
        //     }
        //     target[i] = max;
        // }
        // return target;
        /*int n = nums.length;
        int[] result = new int[n-k+1];
        PriorityQueue<int[]> queue = new PriorityQueue<>((a,b) -> Integer.compare(b[0],a[0]));
        for(int right=0;right<n;right++){
            queue.offer(new int[]{nums[right],right});
            while(!queue.isEmpty() && queue.peek()[1] <= right - k){
                queue.poll();
            }
            if(right >= k - 1){
                int left = right - k + 1;
                result[left] = queue.peek()[0];
            }
        }
        return result;*/
        int n = nums.length;
        int[] result = new int[n-k+1];
        Deque<Integer> deque = new ArrayDeque<>();
        for(int right=0;right<n;right++){
            while(!deque.isEmpty() && deque.peekFirst() <= right - k){
                deque.pollFirst();
            }
            while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[right]){
                deque.pollLast();
            }
            deque.offerLast(right);

            if(right >= k-1){
                result[right-k+1] = nums[deque.peekFirst()];
            }
        }
        return result;
    }
}
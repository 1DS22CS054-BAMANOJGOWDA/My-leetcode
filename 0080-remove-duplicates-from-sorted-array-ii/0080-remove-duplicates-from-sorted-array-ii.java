class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        if(n <= 2){
            return n;
        }
        int write = 2;
        for(int start=2;start<n;start++){
            if(nums[start] != nums[write-2]){
                nums[write] = nums[start];
                write++;
            }
        }
        return write;
    }
}
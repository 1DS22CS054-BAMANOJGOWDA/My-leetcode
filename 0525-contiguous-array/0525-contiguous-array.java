class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int maxlength = 0;
        int prefixsum = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i] == 0){
                prefixsum--;
            }else{
                prefixsum++;
            }
            if(map.containsKey(prefixsum)){
                int prev = map.get(prefixsum);
                int current = i - prev;
                maxlength = Math.max(maxlength,current);
            }else{
                map.put(prefixsum,i);
            }
        }
        return maxlength;
    }
}
class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty() || t.length() > s.length()){
            return "";
        }
        int left = 0;
        int start = 0;
        int minlength = Integer.MAX_VALUE;
        int[] target = new int[128];
        int[] window = new int[128];
        for(char ch:t.toCharArray()){
            target[ch]++;
        }
        for(int right=0;right<s.length();right++){
            window[s.charAt(right)]++;
            while(isvalid(window,target)){
                int length = right - left +1;
                if (length < minlength) {
                    minlength = length;
                    start = left;
                }
                window[s.charAt(left)]--;
                left++;
            }
        }
        return minlength == Integer.MAX_VALUE ? "" : s.substring(start,start + minlength);
    }
    private boolean isvalid(int[] window,int[] target){

        for(int i=0;i<128;i++){
            if(window[i]<target[i]){
                return false;
            }
        }
        return true;
    }
}

class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();

        int[] target = new int[3];
        int left = 0;
        int count = 0;
        for(int right=0;right<n;right++){
            target[s.charAt(right) - 'a']++;
            while(target[0] > 0 && target[1] > 0 && target[2] > 0){
                count += n - right;
                target[s.charAt(left) - 'a']--;
                left++;
            }
        }
        return count;
    }
}
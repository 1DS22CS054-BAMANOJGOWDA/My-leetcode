class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;
        int left = 1;
        int right = position[n-1] - position[0];
        int ans = 1;
        while(left <= right){
            int mid = left + (right-left)/2;
            int balls = count(position,mid);
            if(balls >= m){
                ans = mid;
                left = mid+1;
            }else{
                right = mid - 1;
            }
        }
        return ans;
    }
    private int count(int[] position,int mindistance){
        int lastposition = position[0];
        int balls = 1;
        for(int i=1;i<position.length;i++){
            int distance = position[i]-lastposition;
            if(distance >= mindistance){
                balls++;
                lastposition = position[i];
            }
        }
        return balls;
    }
}
class Solution {
    public int maxArea(int[] height) {
        int n=height.length;

        int l=0,r=n-1,maxarea=0;
        while(l<r){
            if(height[l]<height[r]){
                maxarea=Math.max(maxarea,(r-l)*height[l]);
                l++;
            }else{
                 maxarea=Math.max(maxarea,(r-l)*height[r]);
                 r--;
            }
        }
        return maxarea;
    }
}

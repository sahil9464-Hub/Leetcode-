class Solution {
    public int rob(int[] nums) {
        int prev2 = 0;
        int prev1 = 0;

        for( int amount : nums){
            int curr = Math.max(prev2 + amount,prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}

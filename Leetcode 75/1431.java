class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxCandies = 0;
        for(int c : candies){
            maxCandies = Math.max(maxCandies,c);
        }

        ArrayList<Boolean> ans = new ArrayList<>();
        for(int c : candies){
            ans.add(c + extraCandies >= maxCandies);
        }
        return ans;
    }
}

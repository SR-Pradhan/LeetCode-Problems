class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;

        int[] ans = new int[n];
        int sqr = 1;

        for(int i = 0; i < n; i++){
            sqr = nums[i] * nums[i];

            ans[i] = sqr;
            sqr = 1;
        }

        Arrays.sort(ans);
        return ans;
    }
}
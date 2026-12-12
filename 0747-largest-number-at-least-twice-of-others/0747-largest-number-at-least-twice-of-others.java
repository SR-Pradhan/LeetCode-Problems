class Solution {
    public int dominantIndex(int[] nums) {

        int max = Integer.MIN_VALUE;
        int count = 0;


        for(int i = 0; i < nums.length; i++){
            max = Math.max(max, nums[i]);

        }

        for(int i = 0; i < nums.length; i++){
            if(max == nums[i]) continue;
            if(max >= nums[i] * 2) count++;
        }

        if(count == nums.length - 1){
                for(int j = 0; j < nums.length; j++){
                    if(max == nums[j]) return j;
                }
            }
        return -1; 
    }
}
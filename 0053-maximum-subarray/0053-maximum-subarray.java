class Solution {
    public int maxSubArray(int[] nums) {
        int max = nums[0];
        int res = nums[0];

        for(int i = 1; i < nums.length; i++){
            int x = max + nums[i];
            int y = nums[i];

            max = Math.max(x, y);

            res = Math.max(res, max);
        }
        return res;
    }
}
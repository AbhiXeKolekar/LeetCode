class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxSum = nums[0];
        int sumForMax = nums[0];
        int minSum = nums[0];
        int sumForMin = nums[0];

        for(int i = 1; i < nums.length; i++){
            sumForMax = Math.max(sumForMax + nums[i], nums[i]);            sumForMin = Math.min(sumForMin + nums[i], nums[i]);

            maxSum = Math.max(maxSum, sumForMax);
            minSum = Math.min(minSum, sumForMin);
        }

        return(Math.max(Math.abs(minSum), maxSum));
    }
}
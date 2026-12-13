class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalSum = 0;

        for(int i = 0; i < nums.length; i++){
            totalSum += nums[i];
        }

        int currentSumMin = nums[0];
        int currentSumMax = nums[0];
        int minSum = nums[0];
        int maxSum = nums[0];

        for(int i = 1; i < nums.length; i++){
            currentSumMin = Math.min(nums[i], currentSumMin + nums[i]);
            minSum = Math.min(minSum, currentSumMin);
            currentSumMax = Math.max(nums[i], currentSumMax + nums[i]);
            maxSum = Math.max(maxSum, currentSumMax);
        }

        if(maxSum < 0) return maxSum;

        return Math.max(maxSum, totalSum - minSum);
    }
}
class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int totalSum = 0;

        for(int i = 0; i < nums.length; i++){
            totalSum += nums[i];
        }

        int currentMin = nums[0];
        int currentMax = nums[0];
        int minSum = nums[0];
        int maxSum = nums[0];

        for(int i = 1; i < nums.length; i++){
            currentMin = Math.min(nums[i], currentMin + nums[i]);
            minSum = Math.min(minSum, currentMin);
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            maxSum = Math.max(maxSum, currentMax);
        }

        if(maxSum < 0) return maxSum;

        return Math.max(maxSum, totalSum - minSum);
    }
}
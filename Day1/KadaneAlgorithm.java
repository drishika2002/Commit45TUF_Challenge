class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int maxi = Integer.MIN_VALUE, runningSum = 0;

        for(int i = 0; i < n; i++) {
            runningSum += nums[i];
            maxi = Math.max(maxi, runningSum);
            if(runningSum < 0) runningSum = 0;
        }

        return maxi;
    }
}

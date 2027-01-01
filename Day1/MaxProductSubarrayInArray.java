class Solution {
    public int maxProduct(int[] nums) {
        int runningProductPrefix = 1, runningProductSuffix = 1;
        int maxi1 = Integer.MIN_VALUE, maxi2 = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++) {
            runningProductPrefix *= nums[i];
            runningProductSuffix *= nums[nums.length-i-1];

            maxi1 = Math.max(runningProductPrefix, maxi1);
            maxi2 = Math.max(runningProductSuffix, maxi2);

            if(runningProductPrefix == 0) runningProductPrefix = 1;
            if(runningProductSuffix == 0) runningProductSuffix = 1;
        }

        return Math.max(maxi1, maxi2);
    }
}

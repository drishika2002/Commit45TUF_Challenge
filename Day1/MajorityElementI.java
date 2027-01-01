class Solution {
    public int majorityElement(int[] nums) {
        int cnt = 1, ele = nums[0];
        for(int i = 1; i < nums.length; i++) {
            if(nums[i] == ele) cnt++;
            else cnt--;

            if(cnt > nums.length/2) break;

            if(cnt == 0) {
                cnt = 1;
                ele = nums[i];
            }
        }

        return ele;
    }
}

class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int max = 0;
        int maxSubarray =Integer.MIN_VALUE;
        int min = 0;
        int minSubarray = Integer.MAX_VALUE;
        int sum = 0;
        for(int i =0;i<nums.length;i++){
            sum+=nums[i];
            max+=nums[i];
            maxSubarray = Math.max(maxSubarray,max);
            if(max<0) {
                max = 0;
            }
            min+=nums[i];
            minSubarray = Math.min(minSubarray,min);
            if(min>0) {
                min = 0;
            }
        }
        if (maxSubarray < 0) {
    return maxSubarray;
}
        return Math.max(maxSubarray,sum-minSubarray);
    }
}
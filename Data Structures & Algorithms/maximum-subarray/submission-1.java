class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int curSum = 0;

        for(int num: nums){
            if(curSum < 0) curSum = 0;
            curSum += num;
            maxSum = Math.max(maxSum, curSum);
        }

        return maxSum;
    }
}

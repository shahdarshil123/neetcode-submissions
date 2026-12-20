class Solution {
    public int maxAscendingSum(int[] nums) {
        int maxSum = 0;
        int currSum = nums[0];
        for(int i = 1; i < nums.length; i++){
            if(nums[i] <= nums[i-1]){
                maxSum = Math.max(currSum, maxSum);
                currSum = 0;
            }
            currSum += nums[i];
        }
        maxSum = Math.max(currSum, maxSum);
        return maxSum;
    }
}
package Commit45.com.commit45.day1;

class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum=Integer.MIN_VALUE;
        int sums =0;
        for(int i=0;i<nums.length;i++){
            sums+=nums[i];
            maxSum=Math.max(sums,maxSum);
            if(sums<0){
                sums=0;
            }
        }
        return maxSum;
    }
}
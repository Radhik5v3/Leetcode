class Solution {
    public int maxAscendingSum(int[] nums) {
       
        int maxSum=nums[0];
        int sum=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>nums[i-1]){
             sum=sum+nums[i];
            }
            else{
                maxSum=Math.max(sum,maxSum);
                sum=nums[i];
            }
           
        }
        return  Math.max(maxSum, sum);
    }
}
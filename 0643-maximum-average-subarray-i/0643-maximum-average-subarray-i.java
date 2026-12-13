class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left=0;
        double sum=0;
        double avg=0;
        double max=Double.NEGATIVE_INFINITY;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(i-left+1>k){
                sum-=nums[left];
                left++;
            }
            if(i-left+1==k){
                avg=sum/k;
                max=Math.max(avg,max);
            }
        }
        return max;
    }
}
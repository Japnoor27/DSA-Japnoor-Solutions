class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int left=0,prod=1,cnt=0;
        if(k<=1) return 0;
        for(int i=0;i<nums.length;i++){
            prod*=nums[i];
           while(prod>=k){
                prod/=nums[left];
                left++;
            }
            if(prod<k){
                cnt+=i-left+1;
                
            }
        }
        return cnt;
    }
}
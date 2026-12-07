class Solution {
    public int minimumAverageDifference(int[] nums) {
      long total=0;
      int ind=0;
        long mindiff=Long.MAX_VALUE;
        for(int num:nums){
            total+=num;
        }
        long left=0;
        long right=0;
        for(int i=0;i<nums.length;i++){
            left+=nums[i];
            right=total-left;
        long left_avg=left/(i+1);
         long right_avg=0;
          if(i==nums.length-1)  right_avg=0;
         else right_avg=right/(nums.length-i-1);
          long diff=Math.abs(left_avg-right_avg);
            if(diff<mindiff){
                mindiff=diff;
                ind=i;
            }
        }
        return ind;
    }
}
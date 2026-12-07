class Solution {
    public double findMaxAverage(int[] arr, int k) {
        int left=0;
        double sum=0;
    double max = Double.NEGATIVE_INFINITY;
        double avg=0;
    for(int i=0;i<arr.length;i++){
        sum+=arr[i];
         if(i-left+1>k){
            sum-=arr[left];
            left++;

        }
if(i-left+1==k){
    avg=(double)sum/k;
    max=Math.max(avg,max);
}
       
    }
    return (double)max;
    }
}
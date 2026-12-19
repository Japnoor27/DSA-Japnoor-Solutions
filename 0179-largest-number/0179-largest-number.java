class Solution {
    public String largestNumber(int[] nums) {
        int n=nums.length;
        String[] arr=new String[n];
        for(int i=0;i<n;i++){
            arr[i]=Integer.toString(nums[i]);
        }
        Arrays.sort(arr,(a,b)->((b+a).compareTo(a+b)));
                if(arr[0].equals("0")) return "0";

        String sb="";
        for(String num:arr){
            sb+=num;
        }
        return sb;
    }
}
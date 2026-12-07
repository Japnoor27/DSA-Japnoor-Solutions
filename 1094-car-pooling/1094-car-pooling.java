class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diff=new int[1001];
        for(int [] t:trips){
            int num=t[0];
            int from=t[1];
            int to=t[2];
            diff[from]+=num;
            diff[to]-=num;
        }
        int sum=0;
        for(int num:diff){
            sum+=num;
            if(sum>capacity)return false;
        }
        return true;
    }
}
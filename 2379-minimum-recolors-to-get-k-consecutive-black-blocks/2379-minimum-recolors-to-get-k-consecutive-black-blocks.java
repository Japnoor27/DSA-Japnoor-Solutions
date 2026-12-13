class Solution {
    public int minimumRecolors(String blocks, int k) {
        int cnt=0;
        int left=0;
        int min=Integer.MAX_VALUE;
        for(int i=0;i<blocks.length();i++){
            char ch=blocks.charAt(i);
            if(ch=='W') cnt++;
            if(i-left+1>k){
                if(blocks.charAt(left)=='W') cnt--;
                left++;
            }
            if(i-left+1==k){
                min=Math.min(min,cnt);
            }
        }
return min;
    }
}
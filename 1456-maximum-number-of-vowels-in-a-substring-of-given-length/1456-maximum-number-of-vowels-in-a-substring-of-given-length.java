class Solution {
    public boolean isVowel(char ch){
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') return true;
        return false;
    }
    public int maxVowels(String s, int k) {
        int left=0;
        int max=Integer.MIN_VALUE;
        int cnt=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(isVowel(ch)){
                cnt++;
               
            }
           if(i-left+1>k){
            if(isVowel(s.charAt(left))){
                cnt--;
            }
            left++;
           }
           if(i-left+1==k){
            max=Math.max(cnt,max);
           }
        }
        return max;
    }
}
class Solution {
    public int characterReplacement(String s, int k) {
        HashMap <Character,Integer> map=new HashMap<>();
        int maxfreq=0,left=0;
        int maxlen=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
             maxfreq=Math.max(maxfreq,map.get(ch));
            
            int chg=(i-left+1)-(maxfreq);
            if(chg>k){
                map.put(s.charAt(left),map.get(s.charAt(left))-1);
                left++;
                if(map.get(s.charAt(left))==0){
                    map.remove(s.charAt(left));
                }
            }
             maxlen=Math.max(maxlen,i-left+1);
        }
        return maxlen;
    }
}
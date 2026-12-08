class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList <Integer> list=new ArrayList<>();
        int[] p_freq=new int[26];
        int[] s_freq=new int[26];
        int left=0;
        for(int i=0;i<p.length();i++){
            p_freq[p.charAt(i)-'a']++;
        }

for(int i=0;i<s.length();i++){
            s_freq[s.charAt(i)-'a']++;
            if(i-left+1>p.length()){
                s_freq[s.charAt(left)-'a']--;
                left++;
            }
            if(i-left+1==p.length()){
if(Arrays.equals(s_freq,p_freq)){
    list.add(left);
}
            }
        }
        return list;
    }
}
class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String,Integer> map=new HashMap <>();
        HashMap <String,Integer> map1=new HashMap<>();
        for(String w1:words1){
            map.put(w1,map.getOrDefault(w1,0)+1);
        }
         for(String w2:words2){
            map1.put(w2,map1.getOrDefault(w2,0)+1);
        }
        int cnt=0;
        for(String key:map.keySet()){
            if(map.get(key)==1 && map1.getOrDefault(key,0)==1) cnt++;
        }
        
        return cnt;
    }
}
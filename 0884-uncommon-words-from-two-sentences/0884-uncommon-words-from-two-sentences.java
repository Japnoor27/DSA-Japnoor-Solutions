class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] words1=s1.split(" ");
        String[] words2=s2.split(" ");
        ArrayList<String> arr=new ArrayList<>();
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
            if(map.get(key)==1 && map1.getOrDefault(key,0)==0  ) {
                arr.add(key);
            }
            
        }
        for(String key:map1.keySet()){
            if(map1.get(key)==1 && map.getOrDefault(key,0)==0  ) {
                arr.add(key);
            }
            
        }
        int size=arr.size();
        String[] a=new String[size];
        int i=0;
        for(String str: arr){
            a[i++]=str;
        }
        return a;
    }
}
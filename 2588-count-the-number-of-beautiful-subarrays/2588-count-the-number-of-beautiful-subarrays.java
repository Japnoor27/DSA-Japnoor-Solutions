class Solution {
    public long beautifulSubarrays(int[] nums) {
        HashMap <Long,Integer> map=new HashMap <>();
        map.put(0L,1);
        long cnt=0;
       long xor=0;
        for(int i=0;i<nums.length;i++){
            xor=xor^nums[i];
            if(map.containsKey(xor)) cnt+=map.get(xor);
            map.put(xor,map.getOrDefault(xor,0)+1);
        }
        return cnt;
    }
}
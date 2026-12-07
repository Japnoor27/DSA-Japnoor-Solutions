class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int odd=0,cnt=0;
        HashMap <Integer,Integer> map=new HashMap <>();
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
            if(nums[i]%2!=0) odd++;
            int diff=odd-k;
            if(map.containsKey(diff)) cnt+=map.get(diff);
            map.put(odd,map.getOrDefault(odd,0)+1);
        }
        return cnt;
    }
}
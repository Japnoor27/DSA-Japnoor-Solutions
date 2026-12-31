class Solution {
    public int countLargestGroup(int n) {
        HashMap <Integer,Integer> map=new HashMap<>();
        for(int i=1;i<=n;i++){
            int temp=i;
            if(i<=9){
                map.put(i,map.getOrDefault(i,0)+1);
            }
            else{
                int sum=0;
                while(temp>0){
                    int rem=temp%10;
                    sum+=rem;
                    temp/=10;
                }
                map.put(sum,map.getOrDefault(sum,0)+1);
            }
        }
        int max=0,cnt=0;
        for(int val:map.values()){
            max=Math.max(max,val);
        }
        for(int val:map.values()){
            if(val==max) cnt++;
        }return cnt;
    }
}
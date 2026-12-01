class Solution {
    public int findMirrorException(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            int n=num;
            int rev=0;
            while(n!=0){
int rem=n%10;
rev=rev*10+rem;
n=n/10;
            }
         map.put(num,rev);
        }

for(int key:map.keySet()){
    boolean flag=false;
    for(int num:nums){
        if(num==map.get(key)){
            flag=true;
        }
    }
    if(flag==false) return key;}
    return -1;
}
}
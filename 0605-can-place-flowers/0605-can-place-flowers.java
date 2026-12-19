class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int num=flowerbed.length;
        for(int i=0;i<num;i++){
            if(flowerbed[i]==0 && (i==0 || flowerbed[i-1]==0) && (i==num-1 || flowerbed[i+1]==0)){
 n--;
 flowerbed[i]=1;
            }
        }
        if(n<=0) return true;
        return false;
    }
}
class Solution {
    public int firstMatchingIndex(String s) {
        // for(int i=0;i<s.length();i++){
        //     if(s.charAt(i)==s.charAt(s.length()-i-1)){
        //         return i;
        //     }
        // }
        // return -1;
        int st=0;
        int e=s.length()-1;
        while(st<=e){
           if(s.charAt(st)==s.charAt(e)) return st;
           
           st++;
           e--;
        }
        return -1;
    }
}
class Solution {
    public int maxPower(String s) {
        int n=s.length();
        int count=1;
        int maxlen=1;
        for(int i=1;i<n;i++){
            if(s.charAt(i)==s.charAt(i-1)){
                count++;
            }else{
                count=1;
            }
            maxlen=Math.max(maxlen,count);
        }
        return maxlen;
    }
}
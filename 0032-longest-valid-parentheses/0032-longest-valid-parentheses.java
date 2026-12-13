class Solution {
    public int longestValidParentheses(String s) {
       Stack<Integer> hs=new Stack<>();
       hs.push(-1);
       int bestlen=0;
       for(int i=0;i<s.length();i++){
        char ch=s.charAt(i);
            if(ch=='('){
                hs.push(i);
            }else{
                hs.pop();
                if(hs.isEmpty()){
                    hs.push(i);
                }else{
                    bestlen=Math.max(bestlen,i-hs.peek());
                }
            }
       } 
       return bestlen;
    }
}
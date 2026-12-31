class Solution {
    public int maxDepth(String s) {
       int openBracket=0;
       int  result=0;
       for(int i=0; i<s.length(); i++){
        char ch=s.charAt(i);
         if(ch=='('){
           openBracket++;
          }else if(ch==')'){
            openBracket--;
          }
          result=Math.max(result,openBracket);
        }
        return result;
    }
}
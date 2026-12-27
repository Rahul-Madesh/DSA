class Solution {
    public int longestValidParentheses(String s) {
        int ln = 0;
        Stack<Integer> st = new Stack<>();
        st.push(-1);
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                st.push(i);
            }
            else{
                st.pop();
                if(st.isEmpty()){
                    st.push(i);
                }
                else{
                    ln = Math.max(ln,i-st.peek());
                }
            }
        }
        return ln;
    }
}
class Solution {
    public boolean isValid(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='(' || s.charAt(i)=='{' || s.charAt(i)=='['){
                st.push(s.charAt(i));
            }
            else{
                if(!st.isEmpty()){
                    char top=st.peek();
                    if(s.charAt(i)==')' && top=='(' ||s.charAt(i)=='}' && top=='{' || s.charAt(i)==']' && top=='[' ){
                        st.pop();
                    }
                    else{
                        return false;
                    }
                }
                else{
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}

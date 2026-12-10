class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String>st=new Stack<>();
        for(String c:tokens){
           if(c.length()==1){
            if(c.equals("+")){
                int a=Integer.parseInt(st.pop()),b=Integer.parseInt(st.pop());
                st.push(String.valueOf(a+b));
            }
            else if(c.equals("-")){
                int a=Integer.parseInt(st.pop()),b=Integer.parseInt(st.pop());
                st.push(String.valueOf(b-a));
            }
            else if(c.equals("*")){
                int a=Integer.parseInt(st.pop()),b=Integer.parseInt(st.pop());
                st.push(String.valueOf(a*b));
            }
            else if(c.equals("/")){
                int a=Integer.parseInt(st.pop()),b=Integer.parseInt(st.pop());
                st.push(String.valueOf(b/a));
            }else{
                st.push(c);
            }
           }
           else{
            st.push(c);
           }
        }
        return Integer.parseInt(st.pop());
    }
}

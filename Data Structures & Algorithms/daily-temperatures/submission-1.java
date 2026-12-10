class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]>st=new Stack<>();
        int i=temperatures.length-1;
        int arr[]=new int[i+1];
        while(i>=0){
            while(!st.isEmpty() &&st.peek()[0]<=temperatures[i])st.pop();
            if(!st.isEmpty()){
                arr[i]=st.peek()[1]-i;
            }
            st.push(new int[]{temperatures[i],i});
            i--;
        }       
        return arr; 
    }
}

class Solution {
    static int[]dp;
    static int min(int[]arr,int i){
        
        if(i>=arr.length)return 0;
        if(dp[i]!=-1)return dp[i];
        return dp[i]=Math.min(min(arr,i+1),min(arr,i+2))+arr[i];
    }
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        dp=new int[n];
        Arrays.fill(dp,-1);
        if(cost.length==0 ||cost.length==1)return 0;
        return Math.min(min(cost,0),min(cost,1));
    }
}

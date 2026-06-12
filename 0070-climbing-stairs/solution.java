class Solution {
    public int climbStairs(int n) {
        if(n<=3){
            return n; // using this time limit exceeded
        }
        // return climbStairs(n-1)+climbStairs(n-2);

        // memorization and tabulation are done here 
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        dp[1]=1;
        dp[2]=2;
        dp[3]=3;
        for(int i=4;i<=n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        // int val=fibonnaci(n,dp);
        // return val;
        return dp[n];
    }
	public static int fibonnaci(int n,int[] dp){
	    if(n<=3){
	        return n;
	    }
	    if(dp[n]!=-1){
	        return dp[n];
	    }
	    dp[n]=fibonnaci(n-1,dp)+fibonnaci(n-2,dp);
	    return dp[n];
	}
}

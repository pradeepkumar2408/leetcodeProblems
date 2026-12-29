class Solution {
    int mod = (int)(1e9 + 7);
    int dpCalculate(int n, int minProfit, int[] group, int[] profit, int i, int val, int[][][] dp){
        if(i >= profit.length){
             if(n >= 0 && minProfit <= val) 
                return 1;
            return 0;
        } 
        if(n < 0) return  0;

        if(dp[n][i][val] != -1) 
            return dp[n][i][val];

       

        int take = 0;
        take +=(dpCalculate(n - group[i], minProfit, group, profit, i + 1, val >= 100 ? val : val + profit[i], dp)) % mod;

        int dtake = 0;
        dtake += (dpCalculate(n, minProfit, group, profit, i + 1, val, dp)) % mod;

        return dp[n][i][val] = (take + dtake) % mod;
    }
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        int[][][] dp = new int[n + 1][profit.length + 1][1000];
        for(int i = 0; i <= n ; i++){
            for(int j = 0; j <= profit.length; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return dpCalculate(n, minProfit, group, profit, 0, 0, dp);
    }
}
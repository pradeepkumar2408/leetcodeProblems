class Solution {
    int mod = (int) (1e9 + 7);
    int dpCalculate(int step, int n, Map<Integer, List<Integer>> mp, int i, int[][] dp){
        if(step == n)
            return 1;
        if(dp[step][i] != -1)
            return dp[step][i];
        int ans = 0;
        ArrayList<Integer> list = new ArrayList<>(mp.get(i));
        for(int j = 0; j < list.size(); j++){
            ans = (ans + dpCalculate(step + 1, n , mp, list.get(j), dp)) % mod;
        }
        return dp[step][i] = ans;
    }
    public int knightDialer(int n) {
        Map<Integer, List<Integer>> mp = new HashMap<>();
        mp.put(0, new ArrayList<>(Arrays.asList(6, 4)));
        mp.put(1, new ArrayList<>(Arrays.asList(6, 8)));
        mp.put(2, new ArrayList<>(Arrays.asList(7, 9)));
        mp.put(3, new ArrayList<>(Arrays.asList(4, 8)));
        mp.put(4, new ArrayList<>(Arrays.asList(3, 9, 0)));
        mp.put(6, new ArrayList<>(Arrays.asList(1, 7, 0)));
        mp.put(7, new ArrayList<>(Arrays.asList(2, 6)));
        mp.put(8, new ArrayList<>(Arrays.asList(1, 3)));
        mp.put(9, new ArrayList<>(Arrays.asList(2, 4)));

        int res = 0;
        int[][] dp = new int[n + 1][10];
        for(int i = 0; i <= n; i++)
            Arrays.fill(dp[i], -1);
        for(int i = 0; i <= 9; i++){
            if(i != 5)
            res = (res + dpCalculate(1, n, mp, i, dp)) % mod;
        }
        
        return n == 1 ? res + 1 : res;
    }
}
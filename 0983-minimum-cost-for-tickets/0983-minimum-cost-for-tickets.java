class Solution {
    int upper(int target, int[] days){
        int i = 0, j = days.length - 1, ans = days.length;
        while(i <= j){
            int mid = i + (j - i) / 2;
            if(days[mid] <= target){
                i = mid + 1;  
            }
            else{
                ans = mid;
                j = mid - 1;
            }
        } 
        return ans; 
    }
    int dpCalculate(int i, int[] days, int[] costs, int[] dp){
        
        if(i >= days.length)
            return 0;
        if(dp[i] != -1)
            return dp[i];
        int one = 0, week = 0, month = 0;

        one += costs[0] + dpCalculate(i + 1, days, costs, dp);
        week += costs[1] + dpCalculate(upper(days[i] + 6, days), days, costs, dp);
        month += costs[2] + dpCalculate(upper(days[i] + 29, days), days, costs, dp);

        return dp[i] = Math.min(one, Math.min(week, month));
    }
    public int mincostTickets(int[] days, int[] costs) {
        int[] dp = new int[days.length + 1];
        Arrays.fill(dp, -1);
        return dpCalculate(0, days, costs, dp);
    }
}
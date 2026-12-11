class Solution {
    public int dpCalculate(int index, int[][] intervals, int[] dp, int[] profit){
        if(index >= intervals.length){
            return 0;
        }
       
        if(dp[index] != -1) return dp[index];

        int in = intervals.length, left = index + 1, right = intervals.length - 1, ans = 0;
        while(left <= right){
            int mid = left + (right - left) / 2;
            if(intervals[mid][0] >= intervals[index][1]){
                in = mid;
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        if(in != intervals.length)
            ans = Math.max(ans, intervals[index][2] + dpCalculate(in, intervals, dp, profit));
        int ans2 = 0;
            ans2 = Math.max(ans2, dpCalculate(index + 1, intervals, dp, profit));

        return dp[index] = Math.max(ans, Math.max(ans2, intervals[index][2]));
    }
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        int n = startTime.length;
        int[][] intervals = new int[n][3];
        for(int i = 0; i < n; i++){
            intervals[i][0] = startTime[i];
            intervals[i][1] = endTime[i];
            intervals[i][2] = profit[i];
        }

        Arrays.sort(intervals, Comparator.comparingInt((int[] a) -> a[0])
        .thenComparingInt(a -> a[1]));

        int[] dp = new int[n];
        Arrays.fill(dp, -1);
       
        return dpCalculate(0, intervals, dp, profit);
    }
}
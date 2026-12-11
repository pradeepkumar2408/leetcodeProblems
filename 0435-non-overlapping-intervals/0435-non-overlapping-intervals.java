class Solution {
    public int dpCalculate(int index, int[][] intervals, int[] dp){
        if(index >= intervals.length)
            return 1;
        if(dp[index] != -1)
            return dp[index];
        int ans = 0;
        // for(int i = index + 1; i < intervals.length; i++){
        //     if(intervals[i][0] >= intervals[index][1]){
        //         ans = Math.max(ans, 1 + dpCalculate(i, intervals, dp));
        //     }
        // }
        System.out.println(index);
        int ind = intervals.length;
        int left = index, right = intervals.length - 1;
        while(left <= right){
            int mid = left +( (right - left) / 2);
            if(intervals[mid][0] >= intervals[index][1]){
                ind = mid ;
                right = mid - 1;
            }else{
                left = mid + 1;
            }       
        }
        if(ind != intervals.length){
            ans = Math.max(ans, 1 + dpCalculate(ind, intervals, dp));
        }

        int ans2 = 0;
        ans2 = Math.max(ans2, dpCalculate(index + 1, intervals, dp));
        return dp[index] = Math.max(ans, ans2);
    }
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt((int[] a) -> a[0])
                                          .thenComparingInt(a -> a[1]));
        int[] dp = new int[intervals.length];
        Arrays.fill(dp, -1);
        return  intervals.length - dpCalculate(0,intervals, dp) ;
    }
}
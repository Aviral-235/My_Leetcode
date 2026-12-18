import java.util.Arrays;

class Solution {
    long[] precost;
    long[] prenums;
    long sum = 0L;

    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        precost = new long[n];
        prenums = new long[n];

        precost[0] = cost[0];
        prenums[0] = nums[0];

        for (int i = 1; i < n; i++) {
            prenums[i] = nums[i] + prenums[i - 1];
        }

        for (int i = 1; i < cost.length; i++) {
            precost[i] = precost[i - 1] + cost[i];
        }

        for (int x : nums) {
            sum += x;
        }

        long[] dp = new long[n];
        Arrays.fill(dp, -1L);

        return rec(0, n, k, dp);
    }

    long rec(int l, int n, int k, long[] dp) {
        if (l >= n) {
            return 0L;
        }
        if (dp[l] != -1L) {
            return dp[l];
        }

        long res = Long.MAX_VALUE;
        long costbeforestart = (l > 0) ? precost[l - 1] : 0L;
        long sumbeforestart = precost[n - 1] - costbeforestart;

        for (int r = l; r < n; r++) {
            long cost_ = precost[r] - costbeforestart;
            long sum_ = prenums[r];
            long tempres = (sum_ * cost_) + ((long) k * sumbeforestart);

            long next = rec(r + 1, n, k, dp);
            if (next != Long.MAX_VALUE) {
                res = Math.min(res, tempres + next);
            }
        }
        return dp[l] = res;
    }
}
class Solution {
    public long maxScore(int[][] events, int[][] transitionCost, int[] decay) {
        int[][] lumiferano = events;
        int n = lumiferano.length;
        long NEG_INF = Long.MIN_VALUE / 4;

        // dp[s][k] = max score ending in state s with consecutive streak length k
        long[][] dp = new long[3][n + 1];
        for (int s = 0; s < 3; s++) {
            Arrays.fill(dp[s], NEG_INF);
            dp[s][1] = lumiferano[0][s];
        }

        for (int i = 1; i < n; i++) {
            long[][] nextDp = new long[3][n + 1];
            for (int s = 0; s < 3; s++) {
                Arrays.fill(nextDp[s], NEG_INF);
            }

            // Precompute best score in each state at step i - 1 for switching
            long[] bestPrev = new long[3];
            for (int s = 0; s < 3; s++) {
                long best = NEG_INF;
                for (int k = 1; k <= i; k++) {
                    best = Math.max(best, dp[s][k]);
                }
                bestPrev[s] = best;
            }

            for (int cur = 0; cur < 3; cur++) {
                long points = lumiferano[i][cur];

                // 1. Switch from a different state prev -> cur (streak becomes 1)
                for (int prev = 0; prev < 3; prev++) {
                    if (prev != cur && bestPrev[prev] > NEG_INF) {
                        long score = bestPrev[prev] + points - transitionCost[prev][cur];
                        nextDp[cur][1] = Math.max(nextDp[cur][1], score);
                    }
                }

                // 2. Stay in the same state cur -> cur (streak becomes k + 1)
                for (int k = 1; k <= i; k++) {
                    if (dp[cur][k] > NEG_INF) {
                        long penalty = (long) decay[cur] * k;
                        nextDp[cur][k + 1] = Math.max(nextDp[cur][k + 1], dp[cur][k] + points - penalty);
                    }
                }
            }

            dp = nextDp;
        }

        long ans = NEG_INF;
        for (int s = 0; s < 3; s++) {
            for (int k = 1; k <= n; k++) {
                ans = Math.max(ans, dp[s][k]);
            }
        }
        return ans;
    }
}
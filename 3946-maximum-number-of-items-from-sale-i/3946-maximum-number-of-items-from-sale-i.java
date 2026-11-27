
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int[] freeCount = new int[n];

        int cheapest = Integer.MAX_VALUE;

        // Step 1: Calculate free items for each item
        for (int i = 0; i < n; i++) {

            cheapest = Math.min(cheapest, items[i][1]);

            for (int j = 0; j < n; j++) {

                if (i != j &&
                    items[j][0] % items[i][0] == 0) {

                    freeCount[i]++;
                }
            }
        }

        // Step 2: DP array
        int[] dp = new int[budget + 1];

        // Step 3: Process each item
        for (int i = 0; i < n; i++) {

            int price = items[i][1];

            // First purchase: 0/1 Knapsack
            for (int b = budget; b >= price; b--) {

                dp[b] = Math.max(
                    dp[b],
                    dp[b - price] + freeCount[i] + 1
                );
            }

            // Additional purchases: Unbounded Knapsack
            for (int b = price; b <= budget; b++) {

                dp[b] = Math.max(
                    dp[b],
                    dp[b - price] + 1
                );
            }
        }

        // Step 4: Use remaining budget
        int ans = 0;

        for (int b = 0; b <= budget; b++) {

            ans = Math.max(
                ans,
                dp[b] + (budget - b) / cheapest
            );
        }

        return ans;
    }
}

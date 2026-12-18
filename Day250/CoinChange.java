class Solution {
    public int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        // Fill with a value greater than any possible answer
        Arrays.fill(dp, amount + 1);

        // Base case
        dp[0] = 0;

        // Build answers from 1 to amount
        for (int i = 1; i <= amount; i++) {

            for (int coin : coins) {

                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }

        // If amount couldn't be formed
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
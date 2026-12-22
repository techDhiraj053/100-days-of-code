class Solution {
    public boolean canPartition(int[] nums) {

        int sum = 0;

        // Calculate total sum
        for (int num : nums) {
            sum += num;
        }

        // Odd sum cannot be divided equally
        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        // DP array
        boolean[] dp = new boolean[target + 1];

        // Sum 0 is always possible
        dp[0] = true;

        // Process each number
        for (int num : nums) {

            // Traverse backwards
            for (int j = target; j >= num; j--) {

                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[target];
    }
}
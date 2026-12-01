var uniquePaths = function (m, n) {
  // Create a 2D DP array
  let dp = Array.from({ length: m }, () => Array(n).fill(1));

  // Traverse the grid
  for (let i = 1; i < m; i++) {
    for (let j = 1; j < n; j++) {
      // Paths from top + paths from left
      dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
    }
  }

  return dp[m - 1][n - 1];
};

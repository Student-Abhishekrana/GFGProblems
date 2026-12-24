class Solution {
  public int knapSack(int val[], int wt[], int capacity) {
    // code here
    // tabulation
    int n = val.length;
    int[][] dp = new int[n + 1][capacity + 1];

    for (int i = 1; i < n + 1; i++) {
      for (int j = 1; j < capacity + 1; j++) {

        int v = val[i - 1];
        int w = wt[i - 1];

        if (j >= w) {

          

            int include = v + dp[i][j - w];
            int exclude = dp[i - 1][j];
            dp[i][j] = Math.max(include, exclude);
          

        } else {
          int exclude = dp[i - 1][j];
          dp[i][j] = exclude;
        }
      }
    }
    return dp[n][capacity];
  }
}
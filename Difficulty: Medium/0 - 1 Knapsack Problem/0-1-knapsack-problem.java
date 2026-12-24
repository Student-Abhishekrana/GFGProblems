class Solution {
  public int knapsack(int W, int val[], int wt[]) {
    // code here
    int n = val.length;
    int dp[][] = new int[n + 1][W + 1];
    
    for(int i=0;i<n+1;i++){
        for(int j=0;j<W+1;j++){
            if(i==0){
                dp[i][j]=0;
            }
            if(j==0){
                dp[i][j]=0;
            }
        }
    }
    
    for (int i = 1; i < n + 1; i++) {
      for (int j = 1; j < W + 1; j++) {
          
          
        int v = val[i - 1];
        int w = wt[i - 1];

        if (j >= w) {
          int include = v + dp[i - 1][j - w];
          int exlude =dp[i - 1][j];

          dp[i][j] = Math.max(include, exlude);
        } else {
          dp[i][j] = dp[i - 1][j];
        }
      }
    }
    return dp[n][W];
  }
}

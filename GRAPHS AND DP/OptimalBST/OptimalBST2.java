package OptimalBST;

public class OptimalBST2 {
  public static int sumFreq(int[] freq, int[] dummy, int i, int j) {
    int sum = 0;
    for (int k = i; k <= j; k++) {
      sum += freq[k - 1] + dummy[k];
    }
    sum += dummy[i - 1];
    return sum;
  }

  public static int helper(int[] keys, int[] freq, int[] dummy) {
    int n = keys.length;
    int[][] dp = new int[n + 2][n + 1];

    for (int i = 1; i <= n + 1; i++) {
      dp[i][i - 1] = dummy[i - 1];
    }

    for (int len = 1; len <= n; len++) {
      for (int i = 1; i <= n - len + 1; i++) {
        int j = i + len - 1;
        dp[i][j] = Integer.MAX_VALUE;

        int totalWeight = sumFreq(freq, dummy, i, j);

        for (int k = i; k <= j; k++) {
          int temp = dp[i][k - 1] + dp[k + 1][j] + totalWeight;
          dp[i][j] = Math.min(dp[i][j], temp);
        }
      }
    }
    return dp[1][n];
  }

  public static void main(String[] args) {
    int[] keys = { 10, 12, 20 };
    int[] freq = { 34, 8, 50 };
    int[] dummy = { 15, 10, 20, 5 };

    System.out.println(helper(keys, freq, dummy));
  }
}

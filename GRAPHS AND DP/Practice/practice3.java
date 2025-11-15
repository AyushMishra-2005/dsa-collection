package Practice;

public class practice3 {
  public static int matrixMultiplication(int[] arr) {
    int size = arr.length;
    int[][] dp = new int[size][size];
    for (int i = 0; i < size; i++) {
      dp[i][i] = 0;
    }

    for (int len = 2; len < size; len++) {
      for (int i = 1; i < size - len + 1; i++) {
        int j = i + len - 1;
        dp[i][j] = Integer.MAX_VALUE;

        for (int k = i; k < j; k++) {
          int cost = dp[i][k] + dp[k + 1][j] + arr[i - 1] * arr[k] * arr[j];
          dp[i][j] = Math.min(dp[i][j], cost);
        }
      }
    }

    for (int i = 0; i < size; i++) {
      for (int j = 0; j < size; j++) {
        System.out.print(dp[i][j] + " ");
      }
      System.out.println();
    }

    return dp[1][size - 1];

  }

  public static void main(String[] args) {
    int[] arr = { 5, 4, 6, 2, 7 };
    System.out.println(matrixMultiplication(arr));
  }
}

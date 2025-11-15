package Practice;
// OBST

public class Practice4 {
  public static int findSumFreq(int[] freq, int i, int j){
    int sum = 0;
    for(int k = i; k<=j; k++){
      sum+=freq[k-1];
    }
    return sum;
  }
  public static int obst(int[] freq){
    int size = freq.length;
    int row = size + 2;
    int col = size + 1;
    int[][] dp = new int[row][col];

    for(int i = 1; i<row-1; i++){
      dp[i][i] = freq[i-1];
    }
    
    
    for(int len = 2; len <= size; len++){
      for(int i = 1; i <= size-len+1; i++){
        int j = i + len - 1;
        int sumFreq = findSumFreq(freq, i, j);
        dp[i][j] = Integer.MAX_VALUE;

        for(int k = i; k<=j; k++){
          int cost = dp[i][k-1] + dp[k+1][j] + sumFreq;
          dp[i][j] = Math.min(dp[i][j], cost);
        }
      }
    }

    return dp[1][size];

  }
  public static void main(String[] args) {
    int[] freq = {10, 12, 20};
    System.out.println(obst(freq));
  }  
}































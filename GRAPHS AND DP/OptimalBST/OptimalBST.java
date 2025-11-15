package OptimalBST;
import java.util.*;

// Find the minimum cost of searches when keys are arranged optimally in a binary search Tree
public class OptimalBST {
  public static int sumFreq(int[] freq, int i, int j){
    int sum = 0;
    for(int k = i; k <= j; k++){
      sum += freq[k];
    }
    return sum;
  }
  public static int helper(int[] keys, int[] freq){
    int size = keys.length;
    int dp[][] = new int[size][size];
    
    for(int i = 0; i<size; i++){
      dp[i][i] = freq[i];
    }

    for(int len = 2; len<=size; len++){
      for(int i = 0; i<size-len+1; i++){
        int j = i+len-1; 
        dp[i][j] = Integer.MAX_VALUE;

        int sum = sumFreq(freq, i, j);

        for(int k = i; k<=j; k++){
          int leftCost = (k > i) ? dp[i][k-1] : 0;
          int rightCost = (k < j) ? dp[k+1][j] : 0;

          int cost = leftCost + rightCost + sum;
          dp[i][j] = Math.min(dp[i][j], cost);
        }

      }
    }

    return dp[0][size-1];
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] keys = {10, 12, 20};
    int[] freq = {34, 8, 50};
    System.out.println(helper(keys, freq));
    sc.close();
  }
}

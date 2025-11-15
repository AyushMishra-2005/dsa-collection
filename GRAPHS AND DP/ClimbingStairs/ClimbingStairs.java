package ClimbingStairs;
import java.util.*;

public class ClimbingStairs {
  public static int cs(int idx, int[] dp){
    if(idx == 0 || idx == 1) return 1;

    if(dp[idx] != -1) return dp[idx];

    int left = cs(idx - 1, dp);
    int right = cs(idx - 2, dp);

    return dp[idx] = left + right;
  }
  public static void main(String[] args) {
    int n = 3;
    int[] dp = new int[n+1];
    Arrays.fill(dp, -1);
    System.out.println(cs(3, dp));
  }
}

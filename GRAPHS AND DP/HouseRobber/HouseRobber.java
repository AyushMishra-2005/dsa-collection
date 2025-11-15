package HouseRobber;
import java.util.*;

public class HouseRobber {
  public static int helperMemoization(int idx, int[] arr, int[] dp){
    if(idx == 0) return arr[0];
    if(idx < 0) return 0;
    if(dp[idx] != -1) return dp[idx];

    int pick = arr[idx] + helperMemoization(idx - 2, arr, dp);
    int not_pick = 0 + helperMemoization(idx - 1, arr, dp);

    return dp[idx] = Math.max(pick, not_pick);
  }
  public static int helperTabulation(int[] arr){
    int size = arr.length;
    int[] dp = new int[size];
    dp[0] = arr[0];

    for(int i = 1; i<size; i++){
      int pick = arr[i] + (i-2 < 0 ? 0 : dp[i-2]);
      int not_pick = (i-1 < 0 ? 0 : dp[i-1]);

      dp[i] = Math.max(pick, not_pick);
    }

    return dp[size-1];
  }
  public static void main(String[] args) {
    int[] arr = {2, 1, 4, 9};
    int size = arr.length;
    int[] dp = new int[size];
    Arrays.fill(dp, -1);
    System.out.println(helperMemoization(size-1, arr, dp));
    System.out.println(helperTabulation(arr));
  }
}

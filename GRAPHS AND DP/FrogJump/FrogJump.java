package FrogJump;
import java.util.*;

public class FrogJump {
  public static int helperMemoization(int idx, int[] heights, int[] arr){
    if(idx == 0) return 0;

    if(arr[idx] != -1) return arr[idx];

    int left = helperMemoization(idx - 1, heights, arr) + Math.abs(heights[idx] - heights[idx-1]);

    if(idx != 1){
      int right = helperMemoization(idx - 2, heights, arr) + Math.abs(heights[idx]- heights[idx-2]);

      return arr[idx] = Math.min(left, right);
    }

    return arr[idx] = left;
  }

  public static int helperTabulation(int[] heights){
    int n = heights.length;
    int[] dp = new int[n];
    dp[0] = 0;
    for(int i = 1; i<n; i++){
      int left = dp[i-1] + Math.abs(heights[i] - heights[i-1]);
      if(i != 1){
        int right = dp[i-2] + Math.abs(heights[i] - heights[i-2]);
        dp[i] = Math.min(left, right);
        continue;
      }

      dp[i] = left;
    }

    return dp[n-1];
  }
  public static void main(String[] args) {
    int[] heights = {30, 10, 60, 10, 60, 50};
    int n = heights.length;
    int[] arr = new int[n];
    Arrays.fill(arr, -1);
    System.out.println(helperMemoization(n-1, heights, arr));
    System.out.println(helperTabulation(heights));
  }  
}

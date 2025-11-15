package NinjasTraining;
import java.util.*;

public class NinjasTraining {
  public static int helper(int day, int lastTask, int[][] task, int[][] dp){
    if(day == 0){
      int maxi = 0;
      for(int i = 0; i<2; i++){
        if(i != lastTask){
          maxi = Math.max(maxi, task[day][i]);
        }
      }
      return maxi;
    }

    if(dp[day][lastTask] != -1) return dp[day][lastTask];

    int maxi = 0;
    for(int i = 0; i<=2; i++){
      if(i != lastTask){
        int points = task[day][i] + helper(day-1, i, task, dp);
        maxi = Math.max(points, maxi);
      }
    }

    return dp[day][lastTask] = maxi;

  }
  public static void main(String[] args) {
    int[][] task = {{2, 1, 3}, {3, 4, 6}, {10, 1, 6}, {8, 3, 7}};
    int[][] dp = new int[task.length][4];
    for(int i = 0; i<task.length; i++){
      Arrays.fill(dp[i], -1);
    }
    System.out.println(helper(task.length - 1, 3, task, dp));
  }
}

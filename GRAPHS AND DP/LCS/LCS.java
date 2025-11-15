package LCS;
import java.util.*;

public class LCS {
  public static long countSubsequenceOccurences(String text, String pattern){
    int n = text.length();
    int m = pattern.length();

    long[][] dp = new long[n+1][m+1];

    for(int i = 0; i<=n; i++){
      dp[i][0] = 1;
    }

    for(int i = 1; i<=n; i++){
      for(int j = 1; j<=m; j++){
        dp[i][j] = dp[i-1][j];
        if(text.charAt(i-1) == pattern.charAt(j-1)){
          dp[i][j] += dp[i-1][j-1];
        }
      }
    }

    return dp[n][m];

  }
  public static String helper(String s1, String s2){
    int n = s1.length();
    int m = s2.length();
    int[][] dp = new int[n+1][m+1];

    for(int i = 1; i<n+1; i++){
      for(int j = 1; j<m+1; j++){
        char x = s1.charAt(i-1);
        char y = s2.charAt(j-1);
        if(x == y){
          int val = dp[i-1][j-1] + 1;
          dp[i][j] = val;
        }else{
          int val = Math.max(dp[i-1][j], dp[i][j-1]);
          dp[i][j] = val;
        }
      }
    }

    StringBuilder sb = new StringBuilder();

    int i = n, j = m;

    while(i > 0 && j > 0){
      if(s1.charAt(i-1) == s2.charAt(j-1)){
        sb.append(s1.charAt(i-1));
        i--;
        j--;
      }else if(dp[i-1][j] > dp[i][j-1]){
        i--;
      }else{
        j--;
      }
    }

    System.out.println(dp[n][m]);

    for(i = 0; i<=n; i++){
      for(j = 0; j<=m; j++){
        System.out.print(dp[i][j]+" ");
      }System.out.println();
    }

    return sb.reverse().toString();

  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s1 = "abaaba";
    String s2 = "babbab";
    String lcsString = helper(s1, s2);
    System.out.println(lcsString);
    long occurrenceCount = countSubsequenceOccurences(s1, lcsString);
    System.out.println(occurrenceCount);
    sc.close();
  }
} 

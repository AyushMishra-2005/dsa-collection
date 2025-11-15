package Practice;

public class Practice5 {
  public static void helper(String s1, String s2){
    int n = s1.length();
    int m = s2.length();
    int[][] dp = new int[n+1][m+1];

    for(int i = 1; i<=n; i++){
      for(int j = 1; j<=m; j++){
        char x = s1.charAt(i-1);
        char y = s2.charAt(j-1);
        if(x == y){
          int val = dp[i-1][j-1] + 1;
          dp[i][j] = val;
        }else{
          int val = Math.max(dp[i][j-1], dp[i-1][j]);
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

    System.out.println(sb.toString());


    System.out.println(dp[n][m]);
  }
  public static void main(String[] args) {
    String s1 = "abaaba";
    String s2 = "babbab";
    helper(s1, s2);
    
  }
}

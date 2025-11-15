/* Calculate the total number of ways and display the ways to reach a target in a given maze */

public class RatInMaze {
    public static int getPath(int sr, int sc, int er, int ec, String ans){
        if(sr>er || sc>ec){
            return 0;
        }
        if(sr == er && sc == ec){
            System.out.println(ans);
            ans = "";
            return 1;
        }
        int right = getPath(sr+1, sc, er, ec,ans+"r");
        int down = getPath(sr, sc+1, er, ec,ans+"d");
        return right+down;
    }
    public static void main(String[] args) {
        int row = 3;
        int col = 3;
        String ans = "";
        System.out.println(getPath(1,1, row, col, ans));
    }
}






































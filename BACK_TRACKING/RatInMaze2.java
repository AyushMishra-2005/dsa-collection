public class RatInMaze2 {
    public static void printPaths(int sr, int sc, int er, int ec, String ans, boolean[][] maze){
        if(sr > er || sc > ec){
            return;
        }
        if(sr < 0 || sc < 0){
            return;
        }
        if(sr == er && sc == ec){
            System.out.println(ans);
            ans = "";
            return;
        }
        if(maze[sr][sc] == true){
            return;
        }

        maze[sr][sc] = true;

        // right
        printPaths(sr+1, sc, er, ec, ans+"r", maze);
        // down
        printPaths(sr, sc+1, er, ec, ans+"d", maze);
        // left
        printPaths(sr-1, sc, er, ec, ans+"l", maze);
        // up
        printPaths(sr, sc-1, er, ec, ans+"u", maze);

        maze[sr][sc] = false;

    }
    public static void main(String[] args) {
        int rows = 3;
        int cols = 3;
        String ans = "";
        boolean[][] maze = new boolean[rows][cols];
        printPaths(0,0, rows-1, cols-1, ans, maze);
    }
}





















































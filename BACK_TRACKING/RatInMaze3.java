/* Rat can only move right size and down size */

public class RatInMaze3 {
    public static void getPaths(int sr, int sc, int er, int ec, int[][] maze, String path){
        if(sr > er || sc > ec){
            return;
        }
        if(sr == er && sc == ec){
            System.out.println(path);
            path = "";
            return;
        }
        if(maze[sr][sc] == 0){
            return;
        }
        
        // for going right side
        getPaths(sr, sc+1, er, ec, maze, path+"r");

        // for goint down side
        getPaths(sr+1, sc, er, ec, maze, path+"d");
    }
    public static void main(String[] args) {
        int[][] maze = {{1,0,1,1,1,1},
                        {1,1,1,1,0,1},
                        {0,1,1,1,1,1},
                        {0,0,1,0,1,1}};
        getPaths(0, 0, maze.length-1, maze[0].length-1, maze, "");
        
    }
}





































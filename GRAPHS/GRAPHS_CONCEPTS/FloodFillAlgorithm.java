package GRAPHS_CONCEPTS;

public class FloodFillAlgorithm {
    public static void FloodFill_Algorithm(int[][] image, int sr, int sc, int color){
        helper(image, sr, sc, image[sr][sc], color);
    }
    private static void helper(int[][] image, int sr, int sc, int originalCol, int color){
        if(sr > image.length-1 || sr < 0 || sc>image[0].length-1 || sc < 0){
            return;
        }
        if(image[sr][sc] == color || image[sr][sc] != originalCol){
            return;
        }

        image[sr][sc] = color;
    
        //up
        helper(image, sr-1, sc, originalCol, color);
        //down
        helper(image, sr+1, sc, originalCol, color);
        //right
        helper(image, sr, sc+1, originalCol, color);
        //left
        helper(image, sr, sc-1, originalCol, color);
    }
    public static void main(String[] args) {
        int[][] image = {{1,1,1},
                         {1,1,0},
                         {1,0,1}};
        
        FloodFill_Algorithm(image, 1, 1, 2);
        for(int i = 0; i<image.length; i++){
            for(int j = 0; j<image[i].length; j++){
                System.out.print(image[i][j]+" ");
            }System.out.println();
        }        
    }
}



















































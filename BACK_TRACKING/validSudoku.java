public class validSudoku {
    public static boolean CheckValidSudoku(char[][] board){
        for(int i = 0; i<board.length; i++){
            for(int j = 0; j<board.length; j++){
                if(board[i][j] == '.'){
                    continue;
                }
                if(isValid(board, i, j) == false){
                    return false;
                }
            }
        }
        return true;
        
    }
    public static boolean isValid(char[][] board, int row, int col){
        int x = board.length/3;
        
        for(int i = 0; i<board.length; i++){
            if(i == row){
                continue;
            }
            if(board[row][col] == board[i][col]){
                return false;
            }
        }

        for(int i = 0; i<board.length; i++){
            if(i == col){
                continue;
            }
            if(board[row][col] == board[row][i]){
                return false;
            }
        }

        int i = row/x;
        int j = col/x;

        i = i*3;
        j = j*3;

        for(int l = i; l<i+3; l++){
            for(int m = j; m<j+3; m++){
                if(m == col && l == row){
                    continue;
                }
                if(board[l][m] == board[row][col]){
                    return false;
                }
            }
        }

        return true;
    }
    public static void main(String[] args) {
        char[][] board =    {{'5', '3', '.', '.', '7', '.', '.', '.', '.'}
                            ,{'6', '.', '.', '1', '9', '5', '.', '.', '.'}
                            ,{'.', '9', '8', '.', '.', '.', '.', '6', '.'}
                            ,{'8', '.', '.', '.', '6', '.', '.', '.', '3'}
                            ,{'4', '.', '.', '8', '.', '3', '.', '.', '1'}
                            ,{'7', '.', '.', '.', '2', '.', '.', '.', '6'}
                            ,{'.', '6', '.', '.', '.', '.', '2', '8', '.'}
                            ,{'.', '.', '.', '4', '1', '9', '.', '.', '5'}
                            ,{'.', '.', '.', '.', '8', '.', '.', '7', '9'}};
        System.out.println(CheckValidSudoku(board));
    
    }
}



















































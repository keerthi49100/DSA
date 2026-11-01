package recursion;

public class NQueens {
    public static void main(String[] args) {
        int n = 5;
        int board[][] = new int[n][n];
        System.out.println(nQueens(board,0));
    }
    static int nQueens(int board[][], int row){
        if(row == board.length){
            print(board);
            return 1;
        }
        int count = 0;
        for(int col = 0; col < board.length; col++){
            if(isSafe(board,row,col)){
                board[row][col] = 1;
                count += nQueens(board,row+1);
                board[row][col] = 0;
            }
        }
        return count;
    }
    static boolean isSafe(int board[][], int row, int col){
        if (row < 0 || col < 0 || row > board.length -1 || col > board.length -1){
            return false;
        }
        for(int i = 0; i < row; i++){
            if(board[i][col] == 1){return false;}
        }
        for(int i = row-1,j = col+1; i >= 0 && j < board.length; i--, j++){
            if(board[i][j] == 1){return false;}
        }
        for(int i = row -1, j = col - 1; i >= 0 && j >= 0; i--, j--){
            if(board[i][j] == 1){return false;}
        }
        return true;
    }
    static void print(int board[][]){
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                if(board[i][j] == 1) {
                    System.out.print("Q"+" ");
                }else{
                    System.out.print("X"+" ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}

package recursion;

public class NKnights {
    public static void main(String[] args) {
        int n = 4;
        int board[][] = new int[n][n];
        System.out.println(nKnights(board,0,0,n));
    }
    static int nKnights(int board[][], int row, int col, int knights){
        if(knights == 0){
            print(board);
            return 1;
        }
        int count = 0;
        if(row == board.length -1 && col == board.length){return 0;}
        if(col == board.length){
            count += nKnights(board,row+1,0,knights);
            return count;
        }
        if(isSafe(board,row,col)){
            board[row][col] = 1;
            count += nKnights(board,row,col+1,knights-1);
            board[row][col] = 0;
        }
        count += nKnights(board,row,col+1,knights);
        return count;
    }
    static boolean isSafe(int board[][], int row, int col){
        if(row < 0 || col < 0 || row >= board.length || col >= board.length){return false;}
        if(row >= 1 && col < board.length - 2){
            return (board[row-1][col+2] != 1);
        }
        if(row >= 1 && col >= 2){
            return (board[row-1][col-2] != 1);
        }
        if(row < board.length - 1 && col >= 2){
            return (board[row+1][col-2] != 1);
        }
        if(row < board.length -1 && col < board.length - 2){
            return (board[row+1][col+2] != 1);
        }
        if(row >= 2){
            return (board[row-2][col+1] != 1);
        }
        if(row >= 2 && col >= 1){
            return (board[row-2][col-1] != 1);
        }
        if(row < board.length -2 && col >= 1){
            return (board[row+2][col-1] != 1);
        }
        if(row < board.length -2 && col < board.length - 1){
            return (board[row+2][col+1] != 1);
        }
        return true;
    }
    static void print(int board[][]){
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
}

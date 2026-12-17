package backtracking;

import java.util.Arrays;

public class SudokuSolver {
    public static void main(String[] args) {
        SudokuSolver solver = new SudokuSolver();
        int[][] board = {{1,0,3,4},{0,0,2,1},{0,1,4,2},{2,4,1,0}};
        if(solver.solve(board)){
            for(int i = 0; i < board.length; i++){
                System.out.println(Arrays.toString(board[i]));
            }
        }
    }
    boolean solve(int[][] board){
        int i = 0,j = 0;
        boolean breaked = false;
        for(i = 0; i < board.length; i++){
            for(j = 0; j < board[i].length; j++){
                if(board[i][j] == 0){
                    breaked = true;
                    break;
                }
            }
            if(breaked){
                break;
            }
        }
        if(i == board.length && j == board[0].length){return true;}
        for(int x = 1; x <= board.length; x++){
            if(isSafe(board,i,j,x)){
                board[i][j] = x;
                if(solve(board)){return true;}
                board[i][j] = 0;
            }
        }
        return false;
    }
    boolean isSafe(int[][] board, int i, int j, int x){
        for(int k = 0; k < board.length; k++){
            if(board[k][j] == x || board[i][k] == x){return false;}
        }
        int s = (int)Math.sqrt(board.length);
        int rs = i - (i%s);
        int cs = j - (j%s);
        for(int k = 0; k < s; k++){
            for(int l = 0; l < s; l++){
                if(board[k+rs][l+cs] == x){return false;}
            }
        }
        return true;
    }
}

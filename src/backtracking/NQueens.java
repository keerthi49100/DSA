package backtracking;

import java.util.ArrayList;

public class NQueens {
    public ArrayList<ArrayList<Integer>> nQueen(int n) {
        // code here
        ArrayList<ArrayList<Integer>> nqueens = new ArrayList<>();
        int[][] board = new int[n][n];
        nQueen(board,nqueens,0);
        return nqueens;
    }

    public void buildSolution(int[][] board, ArrayList<ArrayList<Integer>> nqueens){
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                if(board[i][j] == 1){
                    result.add(j+1);
                }
            }
        }
        nqueens.add(result);
    }

    public void nQueen(int[][] board, ArrayList<ArrayList<Integer>> nqueens, int col){
        if(col == board.length){
            buildSolution(board,nqueens);
            return;
        }
        for(int i = 0; i < board.length; i++){
            if(isSafe(board,i,col)){
                board[i][col] = 1;
                nQueen(board,nqueens,col+1);
                board[i][col] = 0;
            }
        }
    }

    public boolean isSafe(int[][] board, int row, int col){
        for(int i = 0; i < col; i++){
            if(board[row][i] == 1){return false;}
        }
        for(int i = row, j = col; i >= 0 && j >= 0; i--,j--){
            if(board[i][j] == 1){return false;}
        }
        for(int i = row, j = col; i < board.length && j >= 0; i++,j--){
            if(board[i][j] == 1){return false;}
        }
        return true;
    }
}

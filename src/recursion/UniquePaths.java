package recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class UniquePaths {
    public static void main(String[] args) {
        System.out.println(uniquePaths(3,7));
        uniquePaths("",3,3);
        System.out.println(uniquePathsRet("",3,3));
        System.out.println(uniquePathsRetDiagnol("",3,3));
        boolean maze[][] = {
                {true, true, true},
                {true, false, true},
                {true, true, true}
        };
        uniquePathsWithObstacles("",maze,0,0);
        System.out.println(uniquePathsWithObstaclesRet("",maze,0,0));
    }
    public static int uniquePaths(int m, int n) {
        /*if(m == 1 || n == 1){return 1;}
        return uniquePaths(m-1,n) + uniquePaths(m,n-1);*/
        if(m == 0 || n == 0){return 1;}
        int grid[][] = new int[m][n];
        Arrays.fill(grid[0],1);
        for(int i = 0; i < m; i++){
            grid[i][0] = 1;
        }
        for(int i = 1; i < m; i++){
            for(int j = 1; j < n; j++){
                grid[i][j] = grid[i-1][j] + grid[i][j-1];
            }
        }
        return grid[m-1][n-1];
    }
    static void uniquePaths(String p, int m, int n){
        if(m == 1 && n == 1){
            System.out.println(p);
            return;
        }
        if(m > 1){
            uniquePaths(p+"D",m-1,n);
        }
        if(n > 1){
            uniquePaths(p+"R",m,n-1);
        }
    }
    static ArrayList<String> uniquePathsRet(String p, int m, int n){
        if(m == 1 && n == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> result = new ArrayList<>();
        if(m > 1){
            result.addAll(uniquePathsRet(p+"D",m-1,n));
        }
        if(n > 1){
            result.addAll(uniquePathsRet(p+"R",m,n-1));
        }
        return result;
    }
    static ArrayList<String> uniquePathsRetDiagnol(String p, int m, int n){
        if(m == 1 && n == 1){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> result = new ArrayList<>();
        if(m> 1 && n > 1){
            result.addAll(uniquePathsRetDiagnol(p+"D",m-1,n-1));
        }
        if(m > 1){
            result.addAll(uniquePathsRetDiagnol(p+"V",m-1,n));
        }
        if(n > 1){
            result.addAll(uniquePathsRetDiagnol(p+"H",m,n-1));
        }
        return result;
    }
    static void uniquePathsWithObstacles(String p, boolean maze[][], int row, int col){
        if(row == maze.length -1 && col == maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(!maze[row][col]){return;}
        if(row < maze.length - 1){
            uniquePathsWithObstacles(p+"D",maze,row+1,col);
        }
        if(col < maze[0].length - 1){
            uniquePathsWithObstacles(p+"R",maze,row,col+1);
        }
    }

    static ArrayList<String> uniquePathsWithObstaclesRet(String p, boolean maze[][], int row, int col){
        ArrayList<String> res = new ArrayList<>();
        if(row == maze.length -1 && col == maze[0].length-1){
            res.add(p);
            return res;
        }
        if(!maze[row][col]){return res;}
        if(row < maze.length - 1){
            res.addAll(uniquePathsWithObstaclesRet(p+"D",maze,row+1,col));
        }
        if(col < maze[0].length - 1){
            res.addAll(uniquePathsWithObstaclesRet(p+"R",maze,row,col+1));
        }
        return res;
    }
}

package backtracking;

import java.util.ArrayList;
import java.util.Collections;

public class RateinMaze2 {
    String dir = "DRUL";
    int[] row = {1,0,-1,0};
    int[] col = {0,1,0,-1};
    public ArrayList<String> ratInMaze(int[][] maze) {
        ArrayList<String> result = new ArrayList<>();
        if(maze[0][0] == 0 || maze[maze.length-1][maze[0].length-1] == 0){return result;}
        solveMaze(maze,result,0,0,new StringBuilder());
        Collections.sort(result);
        return result;
    }
    public void solveMaze(int[][] maze, ArrayList<String> result, int i, int j, StringBuilder path){
        if(i == maze.length-1 && j == maze[0].length-1){
            result.add(path.toString());
            return;
        }
        maze[i][j] = 0;
        for(int k = 0; k < row.length; k++){
            int nextI = i + row[k], nextJ = j + col[k];
            if(isSafe(maze,nextI,nextJ)){
                path.append(dir.charAt(k));
                solveMaze(maze,result,nextI,nextJ,path);
                path.deleteCharAt(path.length()-1);
            }
        }
        maze[i][j] = 1;
    }
    public boolean isSafe(int[][] maze, int i, int j){
        return i >= 0 && j >= 0 && i < maze.length && j < maze[0].length && maze[i][j] == 1;
    }
}

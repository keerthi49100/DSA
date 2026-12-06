package backtracking;

public class RatInMaze {
    public static void main(String[] args) {
        int[][] maze = {{1,0,1},{1,1,0},{0,1,1}};
        solveMaze(maze);
    }
    public static void solveMaze(int[][] maze){
        if(solveMaze(maze,0,0)){
            printMaze(maze);
        }
    }
    public static boolean solveMaze(int[][] maze, int i, int j){
        if(maze[0][0] == 0 || maze[maze.length-1][maze[0].length-1] == 0){return false;}
        if(i == maze.length-1 && j == maze[0].length-1){maze[i][j] = 1;return true;}
        if(isSafe(maze,i,j)){
            maze[i][j] = 1;
            if(solveMaze(maze,i+1,j) || solveMaze(maze,i,j+1)){return true;}
            maze[i][j] = 0;
        }
        return false;
    }
    public static boolean isSafe(int[][] maze, int i, int j){
        return i >= 0 && j >= 0 && i < maze.length && j < maze[0].length && maze[i][j] != 0;
    }
    public static void printMaze(int[][] maze){
        for(int i = 0; i < maze.length; i++){
            for(int j = 0; j < maze[0].length; j++){
                System.out.print(maze[i][j]+" ");
            }
            System.out.println();
        }
    }
}

package recursion;

public class AllPaths {
    public static void main(String[] args) {
        boolean maze[][] = {{true,true,true},{true,true,true},{true,true,true}};
        int path[][] = {{0,0,0},{0,0,0},{0,0,0}};
        allPathsPrint("",maze,0,0, path,1);
    }
    static void allPaths(String p, boolean maze[][], int row, int col){
        if(row == maze.length -1 && col == maze[0].length-1){
            System.out.println(p);
            return;
        }
        if(!maze[row][col]){return;}
        maze[row][col] = false;
        if(row < maze.length - 1){
            allPaths(p+"D",maze,row+1,col);
        }
        if(col < maze[0].length - 1){
            allPaths(p+"R",maze,row,col+1);
        }
        if(row > 0){
            allPaths(p+"U",maze,row-1,col);
        }
        if(col > 0){
            allPaths(p+"L",maze,row,col-1);
        }
        maze[row][col] = true;
    }
    static void allPathsPrint(String p, boolean maze[][], int row, int col, int path[][], int step){
        if(row == maze.length -1 && col == maze[0].length-1){
            System.out.println(p);
            path[row][col] = step;
            print(path);
            path[row][col] = 0;
            return;
        }
        if(!maze[row][col]){return;}
        maze[row][col] = false;
        path[row][col] = step;
        if(row < maze.length - 1){
            allPathsPrint(p+"D",maze,row+1,col,path,step+1);
        }
        if(col < maze[0].length - 1){
            allPathsPrint(p+"R",maze,row,col+1,path,step+1);
        }
        if(row > 0){
            allPathsPrint(p+"U",maze,row-1,col,path,step+1);
        }
        if(col > 0){
            allPathsPrint(p+"L",maze,row,col-1,path,step+1);
        }
        maze[row][col] = true;
        path[row][col] = 0;
    }
    static void print(int path[][]){
        for(int i = 0; i < path.length; i++){
            for(int j = 0; j < path[0].length; j++){
                System.out.print(path[i][j]+" ");
            }
            System.out.println();
        }
    }
}

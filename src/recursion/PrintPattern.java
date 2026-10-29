package recursion;

public class PrintPattern {
    public static void main(String[] args) {
        printPattern(4);
        printPattern(4,0);
        printTriangle(4);
        printTriangle(4,0);
    }
    public static void printPattern(int n){
        if(n == 0){return;}
        for(int i = 0; i < n; i++){
            System.out.print("$ ");
        }
        System.out.println();
        printPattern(n-1);
    }
    public static void printPattern(int r, int c){
        if(r == 0){return;}
        if(c < r){
            System.out.print("$ ");
            printPattern(r,c+1);
        }else{
            System.out.println();
            printPattern(r-1,0);
        }
    }
    public static void printTriangle(int n){
        if(n == 0){return;}
        printTriangle(n-1);
        for(int i = 0; i < n; i++){
            System.out.print("$ ");
        }
        System.out.println();
    }
    public static void printTriangle(int r, int c){
        if(r == 0){return;}
        if(c < r){
            printTriangle(r,c+1);
            System.out.print("$ ");
        }else{
            printTriangle(r-1,0);
            System.out.println();
        }
    }
}

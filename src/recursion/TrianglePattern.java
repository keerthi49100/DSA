package recursion;

public class TrianglePattern {
    public static void main(String[] args) {
        printTrianglePattern(1,5);
        printTrianglePattern1(1,5);
        printTrianglePattern2(1,5);
        printTrianglePattern3(1,5, 1);
        printTrianglePattern4(1,5,1);
        printTrianglePattern5(1,5,1);
        printTrianglePattern6(1,5,1);
        printTrianglePattern7(1,5,'A');
    }
    static void printTrianglePattern(int n, int target){
        if(n == target){return;}
        for(int i = 0; i < n; i++){
            System.out.print("* ");
        }
        System.out.println();
        printTrianglePattern(n+1,target);
    }
    static void printTrianglePattern1(int n, int target){
        if(n == target){return;}
        for(int i = 0; i < target - n - 1; i++){
            System.out.print("  ");
        }
        for(int i = 0; i < n; i++){
            System.out.print("* ");
        }
        System.out.println();
        printTrianglePattern1(n+1,target);
    }
    static void printTrianglePattern2(int n, int target){
        if(n == target){return;}
        for(int i = 0; i < target-n; i++){
            System.out.print(" ");
        }
        for(int i = 0; i < n; i++){
            System.out.print("* ");
        }
        System.out.println();
        printTrianglePattern2(n+1,target);
    }
    static void printTrianglePattern3(int n, int target, int p){
        if(n == target){return;}
        for(int i = 0; i < n; i++){
            System.out.print(p+"  ");
        }
        System.out.println();
        printTrianglePattern3(n+1,target,p+1);
    }
    static void printTrianglePattern4(int n, int target, int p){
        if(n == target){return;}
        for(int i = 0; i < target - n - 1; i++){
            System.out.print("  ");
        }
        for(int i = 0; i < n; i++){
            System.out.print(p+" ");
        }
        System.out.println();
        printTrianglePattern4(n+1,target,p+1);
    }
    static void printTrianglePattern5(int n, int target, int p){
        if(n == target){return;}
        for(int i = 0; i < target-n; i++){
            System.out.print(" ");
        }
        for(int i = 0; i < n; i++){
            System.out.print(p+" ");
        }
        System.out.println();
        printTrianglePattern5(n+1,target,p+1);
    }
    static void printTrianglePattern6(int n, int target, int p){
        if(n == target){return;}
        for(int i = 0; i < target-n; i++){
            System.out.print(" ");
        }
        for(int i = 0; i < n; i++){
            System.out.print(p+" ");
            p += 1;
        }
        System.out.println();
        printTrianglePattern6(n+1,target,p);
    }
    static void printTrianglePattern7(int n, int target, char p){
        if(n == target){return;}
        for(int i = 0; i < target-n; i++){
            System.out.print(" ");
        }
        for(int i = 0; i < n; i++){
            System.out.print(p+" ");
            p += 1;
        }
        System.out.println();
        printTrianglePattern7(n+1,target,p);
    }
}

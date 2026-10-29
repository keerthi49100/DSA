package recursion;

public class PrintBoth {
    public static void main(String[] args) {
        print(10);
    }
    static void print(int n){
        if(n < 1){System.out.println();return;}
        System.out.print(n+" ");
        print(n-1);
        System.out.print(n+" ");
    }
}

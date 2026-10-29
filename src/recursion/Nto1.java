package recursion;

public class Nto1 {
    public static void main(String[] args) {
        print(10);
    }
    static void print(int n){
        if(n < 1){return;}
        System.out.print(n+" ");
        print(n-1);
    }
}

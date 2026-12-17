package dp;

import java.util.Arrays;

public class Fibonacci {
    public static void main(String[] args) {
        System.out.println(fibRec(9));
        int[] memo = new int[10];
        Arrays.fill(memo,-1);
        System.out.println(fibMemo(9,memo));
        System.out.println(fibTabulation(9));
        System.out.println(fibonacci(9));
    }
    public static int fibRec(int n){
        if(n == 0 || n == 1){
            return n;
        }else{
            return fibRec(n-1) + fibRec(n-2);
        }
    }
    public static int fibMemo(int n, int[] memo){
        if(memo[n] == -1){
            int res = 0;
            if(n == 0 || n == 1){
                res = n;
            }else{
                res = fibMemo(n-1,memo) + fibMemo(n-2,memo);
            }
            memo[n] = res;
        }
        return memo[n];
    }
    public static int fibTabulation(int n){
        int[] fib = new int[n+1];
        fib[0] = 0;fib[1] = 1;
        for(int i = 2; i <= n; i++){
            fib[i] = fib[i-1] + fib[i-2];
        }
        return fib[n];
    }
    public static int fibonacci(int n){
        int a = 0, b = 1, c = -1;
        if(n == 0){return a;}
        if(n == 1){return b;}
        for(int i = 2; i <= n; i++){
            c = a+b;
            a = b;
            b = c;
        }
        return c;
    }
}

package recursion;

public class ReverseNumber {
    static int rev = 0;
    public static void main(String[] args) {
        reverseNumber(49);
        System.out.println(rev);
        System.out.println(reverseNumber(49 ,0));
        System.out.println(reverseNumberWithHelper(49 ));
    }
    static void reverseNumber(int n){
        if(n == 0){return;}
        rev = rev*10 + n%10;
        reverseNumber(n/10);
    }
    static int reverseNumber(int n, int rev){
        if(n == 0){return rev;}
        rev = rev*10+n%10;
        return reverseNumber(n/10,rev);
    }
    static int reverseNumberWithHelper(int n){
        int digits = (int)Math.log10(n)+1;
        return helper(n,digits);
    }
    static int helper(int n, int digits){
        if(n < 10){return n;}
        int rem = n%10;
        return rem*(int)Math.pow(10,digits-1) + helper(n/10, digits-1);
    }
}

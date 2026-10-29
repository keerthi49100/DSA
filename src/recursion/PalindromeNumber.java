package recursion;

public class PalindromeNumber {
    public static void main(String[] args) {
        System.out.println(494 == reverseNumber(494 ,0));
        System.out.println(4945 == reverseNumber(4945 ,0));
    }
    static int reverseNumber(int n, int rev){
        if(n == 0){return rev;}
        rev = rev*10+n%10;
        return reverseNumber(n/10,rev);
    }
}

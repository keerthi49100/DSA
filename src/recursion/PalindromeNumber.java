package recursion;

public class PalindromeNumber {
    public static void main(String[] args) {
        System.out.println(494 == reverseNumber(494 ,0));
        System.out.println(4945 == reverseNumber(4945 ,0));
        System.out.println(isPalindrome("494",0,2));
    }
    static int reverseNumber(int n, int rev){
        if(n == 0){return rev;}
        rev = rev*10+n%10;
        return reverseNumber(n/10,rev);
    }
    static boolean isPalindrome(String str, int start, int end){
        if(start == end){return true;}
        if(str.charAt(start) != str.charAt(end)){return false;}
        return isPalindrome(str,start+1,end-1);
    }
}

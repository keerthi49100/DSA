package arrays;

public class PalindromeSentence {
    public static void main(String[] args) {
        System.out.println(isPalindrome("Was it a car or a cat I saw?"));
    }
    public static boolean isPalindrome(String s) {
        if(s.length() <= 1){return true;}
        s = s.trim();
        s = s.toLowerCase();
        int start = 0, end = s.length()-1;
        while(start < end){
            if(!(s.charAt(start) >= 'a' && s.charAt(start) <= 'z')){start++;}
            else if(!(s.charAt(end) >= 'a' && s.charAt(end) <= 'z')){end--;}
            else if(s.charAt(start) == ' '){start++;}
            else if(s.charAt(end) == ' '){end--;}
            else if(s.charAt(start) != s.charAt(end)){
                return false;
            } else{start++;end--;}
        }
        return true;
    }
}

package recursion;

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        String str = "aabaabcd";
        String str1 = "abcd";
        String str2 = "aabccdaaefgh";
        System.out.println(longestPalindromicSubStringLength(str,0,str.length()-1,0));
        System.out.println(longestPalindromicSubStringLength(str1,0,str1.length()-1,0));
        System.out.println(longestPalindromicSubStringLength(str2,0,str2.length()-1,0));
    }
    static int longestPalindromicSubStringLength(String str, int start, int end, int count){
        if(start > end){return count;}
        if(start == end){
            return count + 1;
        }
        if(str.charAt(start) == str.charAt(end)){
            count = longestPalindromicSubStringLength(str,start+1,end-1, count + 2);
            return Math.max(count,Math.max(longestPalindromicSubStringLength(str,start,end-1,0) , longestPalindromicSubStringLength(str,start+1,end,0)));
        }else{
            return Math.max(longestPalindromicSubStringLength(str,start,end-1,0) , longestPalindromicSubStringLength(str,start+1,end,0));
        }
    }
    static String longestPalindromicSubString(String str, int start, int end){
        if(start >= end){
            return "";
        }
        if(str.charAt(start) == str.charAt(end)){
            return str.charAt(start) + longestPalindromicSubString(str,start+1,end-1) + str.charAt(end);
        }else{

        }
        return "";
    }
}

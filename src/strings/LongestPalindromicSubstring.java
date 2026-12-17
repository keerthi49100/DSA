package strings;

public class LongestPalindromicSubstring {

    public static String longestPalindromicSubstring(String str){
        if(str == null || str.isEmpty()){return "";}
        int start = 0, end = 0, n = str.length();
        for(int i = 0; i < n; i++){
            int len1 = expandAroundCenter(str,i,i);
            int len2 = expandAroundCenter(str,i,i+1);
            int len = Math.max(len1,len2);
            if(len > end-start){
                start = i - (len-1)/2;
                end = i + (len)/2;
            }
        }
        return str.substring(start,end+1);
    }
    public static int expandAroundCenter(String str, int left, int right){
        while(left>= 0 && right < str.length() && str.charAt(left) == str.charAt(right)){
            left--;right++;
        }
        return right-left-1;
    }
}

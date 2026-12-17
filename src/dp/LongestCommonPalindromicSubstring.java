package dp;

public class LongestCommonPalindromicSubstring {
    public static void main(String[] args) {
        System.out.println(longestPalindrome("babad"));
        System.out.println(lps("babad"));
    }

    public static String longestPalindromeFirstOccurence(String s){
        if(null == s || s.isEmpty()){return "";}
        int start = 0;
        int maxLen = 1;
        for(int i = 0; i < s.length(); i++){
            int[] odd = expandAroundCenterFirstOccurence(s,i,i);
            int[] even = expandAroundCenterFirstOccurence(s,i,i+1);
            int[] bestCandidate = even[1] > odd[1]? even:odd;
            if(bestCandidate[1] > maxLen || (bestCandidate[1] == maxLen && bestCandidate[0] < start)){
                maxLen = bestCandidate[1];
                start = bestCandidate[0];
            }
        }
        return s.substring(start,start+maxLen);
    }

    public static int[] expandAroundCenterFirstOccurence(String s, int left, int right){
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }
        return new int[]{left+1,right-left-1};
    }

    public static String longestPalindrome(String s){
        if(null == s || s.isEmpty()){return "";}
        int start = 0;
        int end = 0;
        for(int i = 0; i < s.length(); i++){
            int len1 = expandAroundCenter(s,i,i);
            int len2 = expandAroundCenter(s,i,i+1);
            int len = Math.max(len1,len2);
            if(len > end-start){
                start = i - (len-1)/2;
                end = i + (len/2);
            }
        }
        return s.substring(start,end+1);
    }
    private static int expandAroundCenter(String s, int left, int right){
        while(left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }
    public static String lps(String s){
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        for(int i = 0; i < n; i++){
            dp[i][i] = true;
        }
        int start = 0, maxLen = 1;
        for(int len = 2; len <= n; len++){
            for(int i = 0; i <= n-len; i++){
                int j = i + len-1;
                if(s.charAt(i) == s.charAt(j)){
                    if(len == 2 || dp[i+1][j-1]){
                        dp[i][j] = true;
                        if(len > maxLen){
                            maxLen = len;
                            start = i;
                        }
                    }
                }
            }
        }
        return s.substring(start,start+maxLen);
    }
}

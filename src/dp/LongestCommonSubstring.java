package dp;

public class LongestCommonSubstring {
    static int res = 0;
    public static void main(String[] args) {
        System.out.println(lcsTabulation("ABCDGH","ACDGHR"));
    }
    public static int lcsTabulation(String s1, String s2) {
        // code here
        int m = s1.length(), n = s2.length(), res = 0;
        int[][] dp = new int[m+1][n+1];
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                    res = Math.max(res,dp[i][j]);
                }else{
                    dp[i][j] = 0;
                }
            }
        }
        return res;
    }
}

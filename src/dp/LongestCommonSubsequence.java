package dp;

import java.util.Arrays;

public class LongestCommonSubsequence {
    public static void main(String[] args) {
        System.out.println(lcsRec("ABCDGH","ACDGR",6,5));
        System.out.println(lcsMemo("ABCDGH","ACDGR"));
        System.out.println(lcsTabulation("UQMKTZEK","MECDRYMM"));
        System.out.println(lcsImprovedTabulation("UQMKTZEK","MECDRYMM"));
    }
    public static int lcsRec(String s1, String s2, int m, int n){
        if(m == 0 || n == 0){return 0;}
        if(s1.charAt(m-1) == s2.charAt(n-1)){
            return 1 + lcsRec(s1,s2,m-1,n-1);
        }else{
            return Math.max(lcsRec(s1,s2,m-1,n),lcsRec(s1,s2,m,n-1));
        }
    }
    public static int lcsMemo(String s1, String s2){
        int m = s1.length(), n = s2.length();
        int[][] memo = new int[m+1][n+1];
        for(int i = 0; i <= m; i++){
            Arrays.fill(memo[i],-1);
        }
        return lcsMemo(s1,s2,memo,m,n);
    }
    public static int lcsMemo(String s1, String s2, int[][] memo, int m, int n){
        if(memo[m][n] == -1){
            if(m == 0 || n == 0){
                memo[m][n] = 0;
            }
            else if(s1.charAt(m-1) == s2.charAt(n-1)){
                memo[m][n] = 1 + lcsMemo(s1,s2,memo,m-1,n-1);
            }else{
                memo[m][n] = Math.max(lcsMemo(s1,s2,memo,m-1,n),lcsMemo(s1,s2,memo,m,n-1));
            }
        }
        return memo[m][n];
    }
    public static int lcsTabulation(String s1, String s2){
        int m = s1.length(), n = s2.length();
        int[][] dp = new int[m+1][n+1];
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else{
                    dp[i][j] = Math.max(dp[i][j-1],dp[i-1][j]);
                }
            }
        }
        System.out.println(printLCS(dp,s1,s2));
        return dp[m][n];
    }
    public static String printLCS(int[][] dp,String s1, String s2){
        int m = s1.length(), n = s2.length(), i = m, j = n;
        StringBuilder lcs = new StringBuilder();
        while(i > 0 && j > 0){
            if(s1.charAt(i-1) == s2.charAt(j-1)){
                lcs.append(s1.charAt(i-1));
                i--;j--;
            }else{
                if(dp[i][j-1] > dp[i-1][j]){
                    j--;
                }else{
                    i--;
                }
            }
        }
        return lcs.reverse().toString();
    }
    public static int lcsImprovedTabulation(String s1, String s2){
        int m = s1.length(), n = s2.length();
        int[] dp = new int[n+1];
        for(int i = 1; i <= m; i++){
            int prev = dp[0];
            for(int j = 1; j <= n; j++){
                int temp = dp[j];
                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[j] = 1 + prev;
                }else{
                    dp[j] = Math.max(dp[j-1],dp[j]);
                }
                prev = temp;
            }
        }
        return dp[n];
    }
}

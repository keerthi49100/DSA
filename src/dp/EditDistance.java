package dp;

import java.util.Arrays;

public class EditDistance {

    public int editDistance(String s1, String s2, int m, int n){
        if(m == 0){return n;}
        if(n == 0){return m;}
        if(s1.charAt(m-1) == s2.charAt(n-1)){
            return editDistance(s1,s2,m-1,n-1);
        }else{
            return Math.min(Math.min(1+editDistance(s1,s2,m,n),1+editDistance(s1,s2,m,n-1)),1+editDistance(s1,s2,m-1,n));
        }
    }

    public int editDistanceMemo(String s1, String s2){
        int m = s1.length(), n = s2.length();
        int[][] memo = new int[m+1][n+1];
        for(int i = 0; i <= m; i++){
            Arrays.fill(memo[i],-1);
        }
        return editDistanceMemo(s1,s2,memo,m+1,n+1);
    }

    public int editDistanceMemo(String s1, String s2, int[][] memo, int m, int n){
        if(m == 0){return n;}
        if(n == 0){return m;}
        if(memo[m][n] == -1){
            if(s1.charAt(m-1) == s2.charAt(n-1)){
                memo[m][n] = editDistance(s1,s2,m-1,n-1);
            }else{
                memo[m][n] = Math.min(Math.min(1+editDistance(s1,s2,m-1,n-1),1+editDistance(s1,s2,m,n-1)),1+editDistance(s1,s2,m-1,n));
            }
        }
        return memo[m][n];
    }
}

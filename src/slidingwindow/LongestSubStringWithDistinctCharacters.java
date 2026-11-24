package slidingwindow;

import java.util.Arrays;

public class LongestSubStringWithDistinctCharacters {
    public static void main(String[] args) {
        System.out.println(longestSubStringNaive1("abac"));
        System.out.println(longestSubStringNaive2("abac"));
        System.out.println(longestSubString("abac"));
    }
    static boolean areDistinct(String str, int i, int j){
        boolean[] visited = new boolean[256];
        for(int k = i; k <= j; k++){
            if(visited[str.charAt(k)]){
                return false;
            }
            visited[str.charAt(k)] = true;
        }
        return true;
    }
    static int longestSubStringNaive1(String str){
        int length = 0;
        for(int i = 0; i < str.length(); i++){
            for(int j = 0; j < str.length(); j++){
                if(areDistinct(str,i,j)){
                    length = Math.max(length,j-i+1);
                }
            }
        }
        return length;
    }

    static int longestSubStringNaive2(String str){
        int length = 0;
        for(int i = 0; i < str.length(); i++){
            boolean[] visited = new boolean[256];
            for(int j = i; j < str.length(); j++){
                if(visited[str.charAt(j)]){
                    break;
                }else{
                    length = Math.max(length,j-i+1);
                    visited[str.charAt(j)] = true;
                }
            }
        }
        return length;
    }
    static int longestSubString(String str){
        int[] prev = new int[256];
        Arrays.fill(prev,-1);
        int i = 0, maxLen = 0;
        for(int j = 0; j < str.length(); j++){
            char ch = str.charAt(j);
            i = Math.max(i,prev[ch]+1);
            int maxEnd = j - i + 1;
            maxLen = Math.max(maxLen,maxEnd);
            prev[ch] = j;
        }
        return maxLen;
    }
}

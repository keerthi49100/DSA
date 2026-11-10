package strings;

import java.util.Arrays;

public class LeftMostRepeatingCharacter {
    public static void main(String[] args) {
        System.out.println(leftMostRepeatingCharacterNaive("abcad"));
        System.out.println(leftMostRepeatingCharacter("abcad"));
        System.out.println(leftMostRepeatingChar("abcad"));
        System.out.println(leftMostRepeatingCharacterUsingVisited("abcad"));
    }
    static int leftMostRepeatingCharacterUsingVisited(String str){
        boolean[] visited = new boolean[256];
        int res = -1;
        for(int i = str.length()-1; i >= 0; i--){
            if(!visited[str.charAt(i)]){
                visited[str.charAt(i)] = true;
            }else{
                res = i;
            }
        }
        return res;
    }
    static int leftMostRepeatingChar(String str){
        int[] fIndex = new int[256];
        Arrays.fill(fIndex,-1);
        int res = Integer.MAX_VALUE;
        for(int i = 0; i < str.length(); i++){
            int index = fIndex[str.charAt(i)];
            if(index == -1){
                fIndex[str.charAt(i)] = i;
            }else{
                res = Math.min(res,index);
            }
        }
        return res==Integer.MAX_VALUE?-1:res;
    }
    static int leftMostRepeatingCharacter(String str){
        int[] freq = new int[256];
        for(char ch : str.toCharArray()){
            freq[ch]++;
        }
        for(int i = 0; i < str.length(); i++){
            if(freq[str.charAt(i)] > 1){
                return i;
            }
        }
        return -1;
    }
    static int leftMostRepeatingCharacterNaive(String str){
        for(int i = 0; i < str.length(); i++){
            for(int j = i + 1; j < str.length(); j++){
                if(str.charAt(i) == str.charAt(j)){
                    return i;
                }
            }
        }
        return -1;
    }
}

package strings;

import java.util.Arrays;

public class LeftMostNonRepeatingCharacter {
    public static void main(String[] args) {
        System.out.println(leftMostNonRepeatingCharacterNaive("geeksforgeeks"));
        System.out.println(leftMostNonRepeatingCharacter("geeksforgeeks"));
        System.out.println(leftMostNonRepeatingCharacterEfficient("geeksforgeeks"));
    }
    static int leftMostNonRepeatingCharacterEfficient(String str){
        int[] fIndex = new int[256];
        Arrays.fill(fIndex,-1);
        for(int i = 0; i < str.length(); i++){
            if(fIndex[str.charAt(i)] == -1){
                fIndex[str.charAt(i)] = i;
            }else{
                fIndex[str.charAt(i)] = -2;
            }
        }
        int res = Integer.MAX_VALUE;
        for(int i = 0; i < 256; i++){
            if(fIndex[i] > 0) {
                res = Math.min(res, fIndex[i]);
            }
        }
        return res;
    }
    static int leftMostNonRepeatingCharacter(String str){
        int[] freq = new int[256];
        for(char ch : str.toCharArray()){
            freq[ch]++;
        }
        for(int i = 0; i < str.length(); i++){
            if(freq[str.charAt(i)] == 1){
                return i;
            }
        }
        return -1;
    }
    static int leftMostNonRepeatingCharacterNaive(String str){
        for(int i = 0; i < str.length(); i++){
            boolean flag = false;
            for(int j = i + 1; j < str.length(); j++){
                if(str.charAt(i) == str.charAt(j)){
                    flag = true;
                    break;
                }
            }
            if(!flag){return i;}
        }
        return -1;
    }
}

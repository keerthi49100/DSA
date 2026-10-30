package recursion;

import java.util.ArrayList;

public class StringPermutation {
    public static void main(String[] args) {
        System.out.println(stringPermutationRet("","abcd"));
        System.out.println(stringPermutationCount("","abcd"));
    }
    static void stringPermutation(String p, String up){
        if(up.isEmpty()){
            return;
        }
        char ch = up.charAt(0);
        for(int i = 0; i < p.length()+1; i++){
            stringPermutation(p.substring(0,i)+ch+p.substring(i),up.substring(1));
        }
    }
    static ArrayList<String> stringPermutationRet(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> result = new ArrayList<>();
            result.add(p);
            return result;
        }
        ArrayList<String> res = new ArrayList<>();
        char ch = up.charAt(0);
        for(int i = 0; i < p.length()+1; i++){
            ArrayList<String> res1 = stringPermutationRet(p.substring(0,i)+ch+p.substring(i),up.substring(1));
            res.addAll(res1);
        }
        return res;
    }
    static int stringPermutationCount(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return 1;
        }
        char ch = up.charAt(0);
        int res = 0;
        for(int i = 0; i < p.length()+1; i++){
            res += stringPermutationCount(p.substring(0,i)+ch+p.substring(i),up.substring(1));
        }
        return res;
    }
}

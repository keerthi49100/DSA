package backtracking;

import java.util.ArrayList;

public class GenerateParantheses {
    public static void main(String[] args) {
        System.out.println(generateParantheses(6));
    }
    public static ArrayList<String> generateParantheses(int n){
        ArrayList<String> result = new ArrayList<>();
        generateParantheses("",0,0,result, n/2);
        return result;
    }
    public static void generateParantheses(String curr, int open, int close, ArrayList<String> result, int n){
        if(curr.length() == 2*n){
            result.add(curr);
            return;
        }
        if(open < n){
            generateParantheses(curr+"(",open+1,close,result,n);
        }
        if(close < open){
            generateParantheses(curr+")",open,close+1,result,n);
        }
    }
}

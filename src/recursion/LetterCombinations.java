package recursion;

import java.util.ArrayList;

public class LetterCombinations {
    public static void main(String[] args) {
        String map[] = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        ArrayList<String> res = new ArrayList<>();
        letterCombinations("","4923",res, map);
        System.out.println(res);
        System.out.println(letterCombinations("","4923",map));
        System.out.println(letterCombinationsCount("","4923",map));
    }
    static void letterCombinations(String p, String up, ArrayList<String> res, String[] map){
        if(up.isEmpty()){
            res.add(p);
            return;
        }
        String text = map[up.charAt(0)-'0'];
        for(char ch : text.toCharArray()){
            letterCombinations(p+ch,up.substring(1),res,map);
        }
    }
    static ArrayList<String> letterCombinations(String p, String up, String[] map){
        if(up.isEmpty()){
            ArrayList<String> res = new ArrayList<>();
            res.add(p);
            return res;
        }
        ArrayList<String> result = new ArrayList<>();
        String text = map[up.charAt(0)-'0'];
        for(char ch : text.toCharArray()){
            result.addAll(letterCombinations(p+ch,up.substring(1),map));
        }
        return result;
    }
    static int letterCombinationsCount(String p, String up, String map[]){
        if(up.isEmpty()){return 1;}
        int count = 0;
        String text = map[up.charAt(0)-'0'];
        for(char ch : text.toCharArray()){
            count += (letterCombinationsCount(p+ch,up.substring(1),map));
        }
        return count;
    }
}

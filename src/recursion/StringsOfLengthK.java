package recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class StringsOfLengthK {
    public static void main(String[] args) {
        Set<Character> set = new HashSet<>();
        set.add('a');
        set.add('b');
        stringsOfLengthK("",set,3);
        System.out.println(stringsOfLengthKRet("",set,3));
    }
    static void stringsOfLengthK(String p, Set<Character> set, int k){
        if(p.length() == k){
            System.out.println(p);
            return;
        }
        for(char ch : set){
            stringsOfLengthK(p+ch,set,k);
        }
    }
    static ArrayList<String> stringsOfLengthKRet(String p, Set<Character> set, int k){
        if(p.length() == k){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        ArrayList<String> result = new ArrayList<>();
        for(char ch : set){
            result.addAll(stringsOfLengthKRet(p+ch,set,k));
        }
        return result;
    }
}

package recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class FindUniquePermutations {
    public static void main(String[] args) {
        System.out.println(findPermutation("AAA"));
    }
    static ArrayList<String> findPermutation(String s) {
        // Code here
        Set<String> set = new HashSet<>();
        ArrayList<String> result = new ArrayList<>();
        findPermutation("",s,set);
        result.addAll(set);
        return result;
    }
    static void findPermutation(String p, String up, Set<String> set){
        if(up.isEmpty()){
            set.add(p);
            return;
        }
        char ch = up.charAt(0);
        for(int i = 0; i < p.length()+1; i++){
            findPermutation(p.substring(0,i)+ch+p.substring(i),up.substring(1),set);
        }
    }
}

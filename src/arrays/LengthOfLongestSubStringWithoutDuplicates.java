package arrays;

import java.util.HashMap;
import java.util.Map;

public class LengthOfLongestSubStringWithoutDuplicates {
    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("au"));
    }
    public static int lengthOfLongestSubstring(String s) {
        if(s.length() <= 1){return s.length();}
        int longestSubString = 0, prevIndex = 0;
        boolean found = false;
        Map<Character,Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                found = true;
                int index = map.get(ch);
                //System.out.println(index+" "+prevIndex+" "+ch+" "+map);
                for(int j = prevIndex; j <= index; j++){
                    map.remove(s.charAt(j));
                }
                longestSubString = Math.max(i-prevIndex,longestSubString);
                prevIndex = index+1;
            }
            map.put(ch,i);
            longestSubString = Math.max(map.size(),longestSubString);
        }
        if(!found){
            longestSubString = Math.max(map.size(),longestSubString);
        }
        return longestSubString;
    }
}

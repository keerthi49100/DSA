package recursion;

import java.util.ArrayList;


public class DecodeString {
    public static void main(String[] args) {
        String str = "12[abc]3[cd]1[ef]";
        System.out.println(decode(str));
    }
    static String decode(String str){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == '['){
                list.add(i);
            }else if (str.charAt(i) == ']'){
                list.add(i);
            }
        }
        System.out.println(list);
        StringBuilder result = new StringBuilder();
        int k = 0;
        for(int i = 0; i < list.size(); i += 2){
            Integer j = Integer.valueOf(str.substring(k, list.get(i)));
            //System.out.println(j);
            k = list.get(i+1)+1;
            String newStr = str.substring(list.get(i)+1,list.get(i+1));
            //System.out.println(newStr);
            for(; j > 0; j--){
                result.append(newStr);
            }
        }
        //System.out.println(result);
        return result.toString();
    }
}

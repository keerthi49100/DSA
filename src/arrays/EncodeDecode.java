package arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class EncodeDecode {
    public static void main(String[] args) {
        String[] arr = {"",""};
        System.out.println(decode(encode(arr)));
    }
    public static String encode(String arr[]) {
        // write your logic to encode the strings
        StringBuilder res = new StringBuilder();
        for(String word : arr){
            res.append(word.length()+"/:"+word);
        }
        return res.toString();
    }

    public static ArrayList<String> decode(String s) {
        // write your logic to decode the string
        ArrayList<String> result = new ArrayList<>();
        int i = 0;
        System.out.println(s);
        while(i < s.length()){
            StringBuilder number = new StringBuilder();
            while(i < s.length() && s.charAt(i) >= '0' && s.charAt(i) <= '9'){
                number.append(s.charAt(i));
                i++;
            }
            Integer num = number.toString().equals("")?0:Integer.valueOf(number.toString());
            i+=1;
            if(i <= s.length()-1){
                if(num == 0){
                    result.add("");
                    i = i+num+1;
                }else{
                    int j = i+1;
                    StringBuilder word = new StringBuilder();
                    while(j < i+1+num){
                        word.append(s.charAt(j));
                        j++;
                    }
                    result.add(word.toString());
                    i = i+num+1;
                }
            }
        }
        return result;
    }
}

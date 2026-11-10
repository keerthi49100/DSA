package strings;

import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseWordsInAString {
    public static void main(String[] args) {
        System.out.println(reverseWordsWithInBuilt(" Welcome to    geeksforgeeks"));
        System.out.println(reverseWords(" Welcome to    geeksforgeeks "));
        System.out.println(reverse(" Welcome to gfg "));
        System.out.println(reverseWordsEfficient(" Welcome to gfg ".toCharArray()));
    }
    static char[] reverseWordsEfficient(char[] str){
        int start = 0;
        for(int end = 0; end < str.length; end++){
            if(str[end] == ' '){
                reverse(str,start,end);
                start = end+1;
            }
        }
        reverse(str,start,str.length-1);
        reverse(str,0,str.length-1);
        return str;
    }
    static void reverse(char[] str, int start, int end){
        while(start < end){
            char temp = str[start];
            str[start] = str[end];
            str[end] = temp;
            start++;end--;
        }
    }
    static String reverse(String str){
        StringBuilder rev = new StringBuilder();
        StringBuilder word = new StringBuilder();
        Deque<String> stack = new ArrayDeque<>();
        for( char ch : str.toCharArray()){
            if(ch == ' '){
                if(!word.toString().trim().equals("")){
                    stack.push(word.toString());
                }
                word = new StringBuilder();
            }else{
                word.append(ch);
            }
        }
        if(word.length() > 0){
            stack.push(word.toString());
        }
        String space = " ";
        while(!stack.isEmpty()){
            if(stack.size() != 1) {
                rev.append(stack.pop()).append(space);
            }else{
                rev.append(stack.pop());
            }
        }
        return rev.toString();
    }
    static String reverseWords(String str){
        StringBuilder rev = new StringBuilder();
        StringBuilder word = new StringBuilder();
        for(int i = str.length()-1; i >= 0; i--){
            if(str.charAt(i) == ' '){
                if(!word.toString().trim().equals("")) {
                    rev.append(word.reverse()).append(" ");
                }
                word = new StringBuilder();
            }else{
                word.append(str.charAt(i));
            }
        }
        if(word.length() > 0){
            rev.append(word.reverse());
        }
        return rev.toString();
    }
    static String reverseWordsWithInBuilt(String str){
        str = str.trim();
        String[] words = str.split("\\s+");
        StringBuilder rev = new StringBuilder();
        for(int i = words.length-1; i >= 0; i--){
            rev.append(words[i]).append(" ");
        }
        return rev.toString();
    }
}

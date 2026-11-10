package neetcode150;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParanthesis {
    public static void main(String[] args) {
        System.out.println(isValid("({}){}[{}]"));
    }
    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if(ch == '(' || ch == '[' || ch == '{'){
                stack.push(ch);
            }else{
                if(stack.isEmpty()){return false;}
                char c = stack.pop();
                if(!isMatching(c,ch)){return false;}
            }
        }
        if(!stack.isEmpty()){return false;}
        return true;
    }
    public static boolean isMatching(char ch1, char ch2){
        return (ch1 == '(' && ch2 == ')') || (ch1 == '{' && ch2 == '}') || (ch1 == '[' && ch2 == ']');
    }
}

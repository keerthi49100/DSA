package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class BalancedParenthesis {
    public static void main(String[] args) {
        System.out.println(isBalanced("(a+b)*{c-d}/[d-a]"));
    }
    public static boolean isBalanced(String word){
        Deque<Character> stack = new ArrayDeque<>();
        for(char ch : word.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            }else if(ch == ')' || ch == '}' || ch == ']'){
                if(stack.isEmpty()){return false;}
                char ch1 = stack.pop();
                if(!isMatching(ch1,ch)){return false;}
            }
        }
        return stack.isEmpty();
    }
    public static boolean isMatching(char ch1, char ch2){
        return (ch1 == '(' && ch2 == ')') || (ch1 == '{' && ch2 == '}') || (ch1 == '[' && ch2 == ']');
    }
}

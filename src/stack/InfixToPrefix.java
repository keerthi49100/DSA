package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class InfixToPrefix {
    Map<Character,Integer> precedenceMap;

    public InfixToPrefix(){
        precedenceMap = new HashMap<>();
        precedenceMap.put(')',0);
        precedenceMap.put('+',1);
        precedenceMap.put('-',1);
        precedenceMap.put('*',2);
        precedenceMap.put('/',2);
    }

    public static void main(String[] args) {
        InfixToPrefix prefix = new InfixToPrefix();
        System.out.println(prefix.prefix("x+y/z-w*u"));
    }

    public String prefix(String infix){
        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder prefix = new StringBuilder();
        for(int i = infix.length()-1; i >= 0; i--){
            char ch = infix.charAt(i);
            if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')){
                prefix.append(ch);
            }else if(ch == ')'){
                stack.push(ch);
            }else if(ch == '('){
                while(!stack.isEmpty() && stack.peek() != ')'){
                    prefix.append(stack.pop());
                }
                stack.pop();
            }else if(ch == '*' || ch == '/' || ch == '+' || ch == '-'){
                if(stack.isEmpty()){
                    stack.push(ch);
                }else{
                    int precedence = getPrecedence(ch);
                    while(!stack.isEmpty() && getPrecedence(stack.peek()) > precedence){
                        prefix.append(stack.pop());
                    }
                    stack.push(ch);
                }
            }
        }
        while(!stack.isEmpty()){
            prefix.append(stack.pop());
        }
        return prefix.reverse().toString();
    }

    int getPrecedence(char ch){
        return precedenceMap.getOrDefault(ch,Integer.MAX_VALUE);
    }
}

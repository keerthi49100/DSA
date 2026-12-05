package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class InfixToPostFix {
   Map<Character,Integer> precedenceMap;

    public InfixToPostFix(){
        precedenceMap = new HashMap<>();
        precedenceMap.put('(',0);
        precedenceMap.put('+',1);
        precedenceMap.put('-',1);
        precedenceMap.put('*',2);
        precedenceMap.put('/',2);
    }

    public static void main(String[] args) {
        InfixToPostFix myPostFix = new InfixToPostFix();
        System.out.println(myPostFix.postFix("a+b/c-d*e"));
    }
    String postFix(String exp){
        StringBuilder result = new StringBuilder();
        Deque<Character> stack = new ArrayDeque<>();
        for(char ch : exp.toCharArray()){
            if((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')){
                result.append(ch);
            }else if(ch == '('){
                stack.push('(');
            }else if(ch == ')'){
                while(!stack.isEmpty() && stack.peek() != '('){
                    result.append(stack.pop());
                }
                if(!stack.isEmpty()) {
                    stack.pop();
                }
            }else if(ch == '+' || ch == '-' || ch == '*' || ch == '/'){
                if(stack.isEmpty()){
                    stack.push(ch);
                }else{
                    int precedence = getPrecedence(ch);
                    while(!stack.isEmpty() && getPrecedence(stack.peek()) >= precedence){
                        result.append(stack.pop());
                    }
                    stack.push(ch);
                }
            }
        }
        while(!stack.isEmpty()){
            result.append(stack.pop());
        }
        return result.toString();
    }
    int getPrecedence(char ch){
        return precedenceMap.getOrDefault(ch,Integer.MAX_VALUE);
    }
}

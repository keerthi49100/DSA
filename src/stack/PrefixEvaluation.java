package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class PrefixEvaluation {
    public static void main(String[] args) {
        System.out.println(evaluatePrefix("* + 10 2 3"));
    }
    static Integer evaluatePrefix(String prefix){
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = prefix.length()-1; i >= 0 ; i--){
            char ch = prefix.charAt(i);
            if(ch == '*' || ch == '/' || ch == '+' || ch == '-'){
                int num1 = stack.pop();
                int num2 = stack.pop();
                int result = 0;
                if(ch == '*'){
                    result = num1*num2;
                }else if(ch == '/'){
                    result = num1/num2;
                }else if(ch == '+'){
                    result = num1+num2;
                }else{
                    result = num1-num2;
                }
                stack.push(result);
            }else if(ch == ' '){
            }else if(ch >= '0' && ch <= '9'){
                int j = i;
                StringBuilder number = new StringBuilder();
                while(j >= 0 && prefix.charAt(j) != ' '){
                    number.append(prefix.charAt(j));
                    j--;
                }
                stack.push(Integer.valueOf(number.reverse().toString()));
                i = j;
            }
            //System.out.println(stack);
        }
        return stack.isEmpty()?null:stack.peek();
    }
}

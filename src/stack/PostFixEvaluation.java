package stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class PostFixEvaluation {
    public static void main(String[] args) {
        System.out.println(postFixEvaluation("10 2 * 3 5 * + 9 -"));
    }
    public static Integer postFixEvaluation(String postFix){
        Deque<Integer> stack = new ArrayDeque<>();
        int result = 0;
        for(int i = 0; i < postFix.length(); i++){
            char ch = postFix.charAt(i);
            if(ch == ' '){continue;}
            if(ch == '*' || ch == '/' || ch == '+' || ch == '-'){
                int num1 = stack.pop();
                int num2 = stack.pop();
                if(ch == '*'){
                    result = num1*num2;
                }else if(ch == '/'){
                    result = num2/num1;
                }else if(ch == '+'){
                    result = num1 + num2;
                }else{
                    result = num2-num1;
                }
                //System.out.println(result);
                stack.push(result);
            }else{
                StringBuilder number = new StringBuilder();
                int j = i;
                while(j < postFix.length() && postFix.charAt(j) != ' '){
                    number.append(postFix.charAt(j));
                    j++;
                }
                //System.out.println(number);
                stack.push(Integer.valueOf(number.toString()));
                i = j;
            }
        }
        return stack.isEmpty()? null:stack.peek();
    }
}

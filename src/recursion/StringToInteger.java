package recursion;

public class StringToInteger {
    public static void main(String[] args) {
        String n = " -049gfg9";
        n = n.trim();
        if(n.charAt(0) == '-'){
            System.out.println(-1*stringToInteger(n.substring(1),0));
        }else{
            System.out.println(stringToInteger(n,0));
        }
    }
    static int stringToInteger(String str, int res){
        if (str.equals("")) {
            return res;
        }
        char ch = str.charAt(0);
        if(ch >= '0' && ch <= '9') {
            int digit = ch-'0';
            res = res*10 + digit;
            return stringToInteger(str.substring(1),res);
        }
        else{
            return res;
        }
    }
}

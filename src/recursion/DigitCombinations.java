package recursion;

public class DigitCombinations {
    public static void main(String[] args) {
        digitCombinations("","123");
    }
    static void digitCombinations(String p, String up){
        if(up.isEmpty()){System.out.println(p);return;}
        char ch = up.charAt(0);
        if(p.length() != 0) {
            digitCombinations(p + " " + ch, up.substring(1));
        }
        digitCombinations(p+ch,up.substring(1));
    }
}

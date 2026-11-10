package strings;

public class ImprovedNaivePatternForDistinct {
    public static void main(String[] args) {
        improvedNaivePatternSearch("ABCABCD","ABCD");
    }
    static void improvedNaivePatternSearch(String text, String pattern){
        int n = text.length(), m = pattern.length();
        for(int i = 0; i <= n-m; ){
            int j;
            for(j = 0; j < m; j++){
                if(pattern.charAt(j) != text.charAt(i+j)){
                    break;
                }
            }
            if(j == m){
                System.out.println(i+"-"+(i+m-1));
            }
            if(j == 0){
                i++;
            }else{
                i = i+j;
            }
        }
    }
}

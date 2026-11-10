package strings;

public class PatternSearching {
    public static void main(String[] args) {
        patternSearching("ABCD","ABCABCD");
        patternSearchingNaive("ABCD","ABCABCD");
    }
    static void patternSearchingNaive(String pattern, String text){
        int m = text.length(), n = pattern.length();
        if(m < n){return;}
        for(int i = 0; i <= m-n; i++){
            int j;
            for(j = 0; j < n; j++){
                if(pattern.charAt(j) != text.charAt(i+j)){
                    break;
                }
            }
            if(j == n){
                System.out.print(i+"-"+(i+pattern.length()-1));
            }
        }
    }
    static void patternSearching(String pattern, String text){
        boolean patternFound = false;
        for(int i = 0; i <= text.length() - pattern.length(); i++){
            if(text.charAt(i) == pattern.charAt(0)){
                boolean found = findFrom(text,pattern,i);
                patternFound = patternFound || found;
            }
        }
        if(!patternFound){
            System.out.println("Not Present");
        }
    }
    static boolean findFrom(String text, String pattern, int index){
        int i = index, j = 0;
        while(i < text.length() && j < pattern.length()){
            if(text.charAt(i) != pattern.charAt(j)){
                return false;
            }
            i++;j++;
        }
        if(j == pattern.length()) {
            System.out.println(index + "-" + (index + pattern.length() - 1));
        }
        return j == pattern.length();
    }
}

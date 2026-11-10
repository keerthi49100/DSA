package strings;

public class StringSubsequence {
    public static void main(String[] args) {
        System.out.println(isSubsequenceNaive("","ABCDE","ADE"));
        System.out.println(isSubsequence("ABCDE","ADE"));
        System.out.println(isSubsequenceRec("ABCDE","ADE",5,3));
    }
    static boolean isSubsequence(String s1, String s2){
        if(s1.length() < s2.length()){return isSubsequence(s2,s1);}
        int i = 0, j = 0;
        while(i < s1.length() && j < s2.length()){
            if(s1.charAt(i) == s2.charAt(j)){
                i++;j++;
            }else{
                i++;
            }
        }
        return j == s2.length();
    }
    static boolean isSubsequenceRec(String s1, String s2, int m, int n){
        if(n == 0){return true;}
        if(m == 0){return false;}
        if(s1.charAt(m-1) == s2.charAt(n-1)){
            return isSubsequenceRec(s1,s2,m-1,n-1);
        }else{
            return isSubsequenceRec(s1,s2,m-1,n);
        }
    }
    static boolean isSubsequenceNaive(String p, String up, String s2){
        if(up.isEmpty()){
            return p.equals(s2);
        }
        boolean isSub = isSubsequenceNaive(p,up.substring(1),s2);
        boolean isSub2 = isSubsequenceNaive(p+up.charAt(0),up.substring(1),s2);
        return isSub || isSub2;
    }
}

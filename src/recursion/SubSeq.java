package recursion;

import java.util.ArrayList;

public class SubSeq {
    public static void main(String[] args) {
        //subseq("ABC","",0);
        //System.out.println();
        //subseq("","ABC");
        //System.out.println(subseqRet("","ABC"));
        //subseqAscii("","ABC");
        System.out.println(subseqAsciiRet("","ABC"));
    }
    static void subseq(String str, String curr, int index){
        if(index == str.length()){
            System.out.println(curr);
            return;
        }
        subseq(str, curr+str.charAt(index),index+1);
        subseq(str, curr,index+1);
    }
    static void subseq(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        subseq(p+ch,up.substring(1));
        subseq(p,up.substring(1));
    }
    static ArrayList<String> subseqRet(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> res = new ArrayList<>();
            res.add(p);
            return res;
        }
        char ch = up.charAt(0);
        ArrayList<String> left = subseqRet(p+ch, up.substring(1));
        ArrayList<String> right = subseqRet(p,up.substring(1));
        left.addAll(right);
        return left;
    }
    static void subseqAscii(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        subseqAscii(p+ch,up.substring(1));
        subseqAscii(p,up.substring(1));
        subseqAscii(p+(ch+0), up.substring(1));
    }
    static ArrayList<String> subseqAsciiRet(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> res = new ArrayList<>();
            res.add(p);
            return res;
        }
        char ch = up.charAt(0);
        ArrayList<String> res1 = subseqAsciiRet(p+ch,up.substring(1));
        ArrayList<String> res2 = subseqAsciiRet(p,up.substring(1));
        ArrayList<String> res3 = subseqAsciiRet(p+(ch+0),up.substring(1));
        res1.addAll(res2);
        res1.addAll(res3);
        return res1;
    }
}

package recursion;

public class RemoveA {
    public static void main(String[] args) {
        System.out.println(removeA("baccad",new StringBuilder(""),0));
        skip(new StringBuilder(""),"baccad");
        System.out.println(skip("baccad"));
        System.out.println(skipApple("bacapplecad"));
        System.out.println(skipAppNotApple("bacapplecadappcd"));
    }
    static String removeA(String str, StringBuilder res, int index){
        if(index == str.length()){return res.toString();}
        if(str.charAt(index) != 'a') {
            res.append(str.charAt(index));
        }
        return removeA(str,res,index+1);
    }
    static void skip(StringBuilder res, String str){
        if(str.isEmpty()){System.out.println(res);return;}
        if(str.charAt(0) != 'a'){
            res.append(str.charAt(0));
        }
        skip(res,str.substring(1));
    }
    static String skip(String str){
        if(str.isEmpty()){return "";}
        if(str.charAt(0) != 'a'){
            return str.charAt(0) + skip(str.substring(1));
        }
        return skip(str.substring(1));
    }
    static String skipApple(String str){
        if(str.isEmpty()){return "";}
        if(str.startsWith("apple")){
            return skipApple(str.substring("apple".length()));
        }
        return str.charAt(0) + skipApple(str.substring(1));
    }
    static String skipAppNotApple(String str){
        if(str.isEmpty()){return "";}
        if(!str.startsWith("apple") && str.startsWith("app")){
            return skipApple(str.substring("app".length()));
        }
        return str.charAt(0) + skipAppNotApple(str.substring(1));
    }
}

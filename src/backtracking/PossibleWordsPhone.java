package backtracking;

import java.util.ArrayList;

public class PossibleWordsPhone {

    public static void main(String[] args) {
        int[] arr = {8,8,1};
        PossibleWordsPhone phone = new PossibleWordsPhone();
        System.out.println(phone.possibleWords(arr));
    }

    public ArrayList<String> possibleWords(int[] arr) {
        // code here
        String[] map = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        ArrayList<String> result = new ArrayList<>();
        possibleWords(arr,map,result,new StringBuilder(),0);
        return result;
    }

    public void possibleWords(int[] arr, String[] map, ArrayList<String> result, StringBuilder res, int index){
        if(index == arr.length){
            result.add(res.toString());
            return;
        }
        if(map[arr[index]].length() != 0) {
            for (char ch : map[arr[index]].toCharArray()) {
                res.append(ch);
                //System.out.println(res);
                possibleWords(arr, map, result, res, index + 1);
                res.deleteCharAt(res.length() - 1);
            }
        }else{
            possibleWords(arr, map, result, res, index + 1);
        }
    }
}

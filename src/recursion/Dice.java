package recursion;

import java.util.ArrayList;

public class Dice {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();
        dice(result,4,new ArrayList<>());
        System.out.println(result);
    }
    static void dice(ArrayList<ArrayList<Integer>> result, int up, ArrayList<Integer> res){
        if(up == 0){
            result.add(res);
        }
        for(int i = 1; i <= 6; i++){
            if(up >= i){
                ArrayList<Integer> list = new ArrayList<>(res);
                list.add(i);
                dice(result,up-i, list);
            }
        }
    }
}

package recursion;

import java.util.ArrayList;

public class Find {
    public static void main(String[] args) {
        int arr[] = {23,49,92,98,49};
        System.out.println(findAllIndex(arr,49,0));
    }
    static ArrayList<Integer> findAllIndex(int arr[], int target, int index){
        ArrayList<Integer> result = new ArrayList<>();
        if(index == arr.length){
            return result;
        }
        if(arr[index] == target){
            result.add(index);
        }
        ArrayList<Integer> answerFromBelowList = findAllIndex(arr,target,index+1);
        result.addAll(answerFromBelowList);
        return result;
    }
}

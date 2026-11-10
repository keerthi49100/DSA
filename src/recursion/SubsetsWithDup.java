package recursion;

import java.util.ArrayList;
import java.util.List;

public class SubsetsWithDup {
    public static void main(String[] args) {
        int nums[] = {1,2,2};
        System.out.println(subsetsWithDup(nums));
    }
    static List<List<Integer>> subsetsWithDup(int nums[]){
        if(nums.length == 0){return new ArrayList<>();}
        List<List<Integer>> result = new ArrayList<>();
        subsetsWithDup(nums,result,new ArrayList<>(),0);
        return result;
    }
    static void subsetsWithDup(int nums[], List<List<Integer>> result, List<Integer> elements, int index){
        if(index == nums.length){
            result.add(new ArrayList<>(elements));
            return;
        }
        elements.add(nums[index]);
        subsetsWithDup(nums,result,elements,index+1);
        elements.removeLast();
        int i = index+1;
        while(i < nums.length && nums[i] == nums[index]){
            i++;
        }
        subsetsWithDup(nums,result,elements,i);
    }
}

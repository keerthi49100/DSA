package recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class SubsetsofAnArray {
    public static void main(String[] args) {
        int arr[] = {23,49,92,98};
        //ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        //subsets(arr,res,new ArrayList<>(),0);
        //System.out.println(res);
        System.out.println(subset(arr));
        System.out.println(subsetIteration(arr));
        int arr1[] = {23,49,92,98,49};
        System.out.println(subsetIterationDuplicates(arr1));
    }
    static void subsets(int arr[], ArrayList<ArrayList<Integer>> res, ArrayList<Integer> elements, int index){
        if(index == arr.length){
            res.add(elements);
            return;
        }
        subsets(arr,res,new ArrayList<>(elements),index+1);
        ArrayList<Integer> resElements = new ArrayList<>(elements);
        resElements.add(arr[index]);
        subsets(arr,res,resElements,index+1);
    }
    static ArrayList<ArrayList<Integer>> subset(int arr[]){
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        Arrays.sort(arr);
        for(int i = 0; i < arr.length; i++){
            ArrayList<ArrayList<Integer>> result = new ArrayList<>();
            for(int j = 0; j < res.size(); j++){
                ArrayList<Integer> list = new ArrayList<>(res.get(j));
                list.add(arr[i]);
                result.add(list);
                result.add(new ArrayList<>(res.get(j)));
            }
            res= result;
            if(i == arr.length-1){
                return result;
            }
        }
        return new ArrayList<>();
    }
    static ArrayList<ArrayList<Integer>> subsetIteration(int arr[]){
        ArrayList<ArrayList<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        for(int num : arr){
            int n = outer.size();
            for(int i = 0; i < n; i++){
                ArrayList<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }
    static ArrayList<ArrayList<Integer>> subsetIterationDuplicates(int arr[]){
        ArrayList<ArrayList<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        int start = 0, end = 0;
        for(int i = 0; i < arr.length; i++){
            start = 0;
            if(i > 0 && arr[i] == arr[i-1]){
                start = end + 1;
            }
            end = outer.size()-1;
            int n = outer.size();
            for(int j = start; j < n; j++){
                ArrayList<Integer> internal = new ArrayList<>(outer.get(j));
                internal.add(arr[i]);
                outer.add(internal);
            }
        }
        return outer;
    }
}

package hashing;

import java.util.HashSet;
import java.util.Set;

public class UnionOfTwoUnSorted {
    public static void main(String[] args) {
        int[] arr1 = {23,49,92,98};
        int[] arr2 = {149,96,49,23};
        System.out.println(findUnionNaive(arr1,arr2));
        System.out.println(findUnion(arr1,arr2));
    }
    public static int findUnion(int[] arr1, int[] arr2){
        Set<Integer> set = new HashSet<>();
        for(int a : arr1){
            set.add(a);
        }
        for(int a : arr2){
            set.add(a);
        }
        return set.size();
    }
    public static int findUnionNaive(int[] arr1, int[] arr2){
        int[] c = new int[arr1.length+ arr2.length];
        for(int i = 0; i < arr1.length; i++){
            c[i] = arr1[i];
        }
        for(int j = 0; j < arr2.length; j++){
            c[arr1.length+j] = arr2[j];
        }
        int result = 0;
        for(int i = 0; i < arr1.length+arr2.length; i++){
            boolean flag = false;
            for(int j = 0; j < i; j++){
                if(c[i] == c[j]){flag = true;break;}
            }
            if(!flag){
                result++;
            }
        }
        return result;
    }
}

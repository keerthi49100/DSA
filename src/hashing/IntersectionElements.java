package hashing;

import java.util.HashSet;
import java.util.Set;

public class IntersectionElements {
    public static void main(String[] args) {
        int[] arr1 = {10,20,30};
        int[] arr2 = {30,20,10};
        intersectionNaive(arr1,arr2);
        intersection(arr1,arr2);
    }
    public static void intersection(int[] arr1, int[] arr2){
        Set<Integer> set = new HashSet<>();
        for(int a : arr2){
            set.add(a);
        }
        for(int a : arr1){
            if(set.contains(a)){
                System.out.print(a+" ");
            }
        }
        System.out.println();
    }
    public static void intersectionNaive(int[] arr1, int[] arr2){
        for(int i = 0; i < arr1.length; i++){
            for(int j = 0; j < arr2.length; j++){
                if(arr1[i] == arr2[j]){
                    System.out.print(arr1[i]+" ");
                    break;
                }
            }
        }
        System.out.println();
    }
}

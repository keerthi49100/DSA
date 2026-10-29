package recursion;

import java.util.ArrayList;

public class Search {
    public static void main(String[] args){
        int arr[] = {23,49,92,98, 49};
        System.out.println(search(arr, 49,arr.length-1));
        System.out.println(searchFromFirst(arr, 49,0));
        System.out.println(searchAllIndex(arr,49,0,new ArrayList<Integer>()));
        System.out.println(searchAllIndexWithoutArg(arr,49,0));
    }
    public static int search(int arr[],int target, int n){
        if(n < 0){return -1;}
        if(arr[n] == target){return n;}
        return search(arr, target,n-1);
    }

    public static int searchFromFirst(int arr[],int target, int n) {
        if(n == arr.length){return -1;}
        if(arr[n] == target){return n;}
        return searchFromFirst(arr, target,n+1);
    }

    public static ArrayList<Integer> searchAllIndex(int arr[], int target, int n, ArrayList<Integer> resultList){
        if(n == arr.length){return resultList;}
        if(arr[n] == target){
            resultList.add(n);
        }
        return searchAllIndex(arr,target,n+1,resultList);
    }
    public static ArrayList<Integer> searchAllIndexWithoutArg(int arr[], int target, int n){
        if(n == arr.length){return new ArrayList<Integer>();}
        ArrayList<Integer> resultList = new ArrayList<>();
        if(arr[n] == target){
            resultList.add(n);
        }
        ArrayList<Integer> bottomResult = searchAllIndexWithoutArg(arr,target,n+1);
        resultList.addAll(bottomResult);
        return resultList;
    }
}

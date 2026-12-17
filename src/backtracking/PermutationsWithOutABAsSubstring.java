package backtracking;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class PermutationsWithOutABAsSubstring {
    public static void main(String[] args) {
        permutations("M".toCharArray(),0,0);
        System.out.println();
        //backtrackPermutations("ABC".toCharArray(),0,2);
        System.out.println(findPermutation("M"));
    }
    static ArrayList<String> findPermutation(String s) {
        // Code here
        //System.out.println(s.length()-1);
        s = s.trim();
        Set<String> resultSet = new HashSet<>();
        char[] arr = s.toCharArray();
        //Arrays.sort(arr);
        //System.out.println(Arrays.toString(arr));
        permutation(arr,resultSet,0,s.length()-1);
        ArrayList<String> result = new ArrayList<>(resultSet);
        return result;
    }

    static void permutation(char[] arr, Set<String> result, int left, int right){
        //System.out.println(arr+"-"+left+"-"+right);
        if(left == right){
            result.add(new String(arr));
            return;
        }
        for(int i = left; i <= right; i++){
            swap(arr,left,i);
            permutation(arr,result,left+1,right);
            swap(arr,left,i);
        }
    }
    static boolean isSafe(char[] arr, int l, int i, int r){
        if(l != 0 && arr[l-1] == 'A' && arr[i] == 'B'){return false;}
        if(r == l+1 && ((arr[i] == 'A' && arr[l] == 'B') || (arr[i] == 'A' && arr[r] == 'B'))){return false;}
        return true;
    }
    static void backtrackPermutations(char[] arr, int l, int r){
        if(l == r){
            String res = new String(arr);
            System.out.print(res+" ");
            return;
        }
        for(int i = l; i <= r; i++){
            if(isSafe(arr,l,i,r)) {
                swap(arr, l, i);
                permutations(arr, l + 1, r);
                swap(arr, l, i);
            }
        }
    }
    static void permutations(char[] arr, int l, int r){
        if(l == r){
            String res = new String(arr);
            if(!res.contains("AB")){
                System.out.print(res+" ");
            }
            return;
        }
        for(int i = l; i <= r; i++){
            swap(arr,l,i);
            permutations(arr,l+1,r);
            swap(arr,l,i);
        }
    }
    static void swap(char[] arr, int left, int right){
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }
}

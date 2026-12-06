package backtracking;


public class PermutationsWithOutABAsSubstring {
    public static void main(String[] args) {
        permutations("ABC".toCharArray(),0,2);
        System.out.println();
        backtrackPermutations("ABC".toCharArray(),0,2);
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

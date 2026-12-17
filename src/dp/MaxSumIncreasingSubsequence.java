package dp;

public class MaxSumIncreasingSubsequence {
    public static void main(String[] args) {
        MaxSumIncreasingSubsequence msis = new MaxSumIncreasingSubsequence();
        System.out.println(msis.msis(new int[]{1,101,2,3,100}));
    }
    public int msis(int[] arr){
        int[] msis = new int[arr.length];
        msis[0] = arr[0];
        int result = arr[0];
        for(int i = 1; i < arr.length; i++){
            msis[i] = arr[i];
            for(int j = 0; j < i; j++){
                if(arr[i] > arr[j]) {
                    msis[i] = Math.max(msis[i], msis[j] + arr[i]);
                    result = Math.max(result, msis[i]);
                }
            }
        }
        return result;
    }
}

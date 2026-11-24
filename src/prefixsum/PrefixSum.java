package prefixsum;

public class PrefixSum {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,-5,6,7,-7,8,9};
        int[] prefixSum = getPrefixSumArray(arr);
        System.out.println(getSum(prefixSum,0,2));
        System.out.println(getSumNaive(arr,0,2));
        System.out.println(getSum(prefixSum,2,7));
        System.out.println(getSumNaive(arr,2,7));
    }
    public static int getSumNaive(int[] arr, int left, int right){
        int res = 0;
        for(int i = left; i <= right; i++){
            res += arr[i];
        }
        return res;
    }
    public static int getSum(int[] prefixSum, int i, int j){
        if(i == 0){
            return prefixSum[j];
        }
        return prefixSum[j] - prefixSum[i-1];
    }
    public static int[] getPrefixSumArray(int[] arr){
        int[] prefixSum = new int[arr.length];
        prefixSum[0] = arr[0];
        for(int i = 1; i < arr.length; i++){
            prefixSum[i] = prefixSum[i-1] + arr[i];
        }
        return prefixSum;
    }
}

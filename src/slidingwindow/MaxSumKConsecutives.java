package slidingwindow;

public class MaxSumKConsecutives {
    public static void main(String[] args) {
        int[] arr = {49,98,23,92,-90,149,298};
        System.out.println(maxSumNaive(arr,3));
        System.out.println(maxSum(arr,3));
    }
    public static int maxSum(int[] arr, int k){
        int sum = 0, maxSum = Integer.MIN_VALUE;
        for(int i = 0; i < k; i++){
            sum += arr[i];
        }
        maxSum = Math.max(sum,maxSum);
        for(int i = k; i < arr.length; i++){
            sum += arr[i] - arr[i-k];
            maxSum = Math.max(sum,maxSum);
        }
        return maxSum;
    }
    public static int maxSumNaive(int[] arr, int k){
        int result = Integer.MIN_VALUE;
        for(int i = 0; i < arr.length-k+1; i++){
            int currSum = 0;
            for(int j = 0; j < k; j++){
                currSum += arr[i+j];
            }
            result = Math.max(result,currSum);
        }
        return result;
    }
}

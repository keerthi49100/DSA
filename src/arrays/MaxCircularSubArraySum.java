package arrays;

public class MaxCircularSubArraySum {
    public static void main(String[] args) {
        int[] arr = {5,-2,3,4};
        System.out.println(maxCircularSumNaive(arr));
        System.out.println(maxCircularSum(arr));
    }
    static int maxCircularSum(int[] arr){
        int maxSum = maxSum(arr);
        if(maxSum < 0){return maxSum;}
        int arrSum = 0;
        for(int i = 0; i < arr.length; i++){
            arrSum += arr[i];
            arr[i] = -arr[i];
        }
        int maxCircularSum = arrSum + maxSum(arr);
        return Math.max(maxSum,maxCircularSum);
    }
    static int maxSum(int[] arr){
        return MaxSubArraySum.maxSum(arr);
    }
    static int maxCircularSumNaive(int[] arr){
        int maxCircularSum = arr[0], n = arr.length;
        for(int i = 0; i < n; i++){
            int currSum = arr[i];
            int currMax = arr[i];
            for(int j = 1; j < n; j++){
                int index = (i+j)%n;
                currSum += arr[index];
                currMax = Math.max(currMax,currSum);
            }
            maxCircularSum = Math.max(maxCircularSum,currMax);
        }
        return maxCircularSum;
    }
}

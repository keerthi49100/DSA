package arrays;

public class MaxSubArraySum {
    public static void main(String[] args) {
        int[] arr = {-5,1,-2,3,-1,2,-2};
        System.out.println(maxSubArraySum(arr));
        System.out.println(maxSum(arr));
    }
    public static int maxSum(int[] arr){
        int maxSum = arr[0], maxEndingHere = arr[0];
        for(int i = 1; i < arr.length; i++){
            maxEndingHere = Math.max(maxEndingHere+arr[i],arr[i]);
            maxSum = Math.max(maxSum,maxEndingHere);
        }
        return maxSum;
    }
    public static int maxSubArraySum(int[] arr){
        int maxSum = Integer.MIN_VALUE, sum = 0;
        for(int a : arr){
            sum += a;
            if(sum < 0){
                maxSum = Math.max(maxSum,sum);
                sum = 0;
            }else {
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }
}

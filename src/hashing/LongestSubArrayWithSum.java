package hashing;

public class LongestSubArrayWithSum {
    public static void main(String[] args) {
        int[] arr = {5,8,-4,-4,23,49,92,98,2,-2};
        System.out.println(longestSubArrayNaive(arr,0));
    }
    public static int longestSubArrayNaive(int[] arr, int sum){
        int maxLength = 0;
        for(int i = 0; i < arr.length; i++){
            int currSum = 0;
            for(int j = i; j < arr.length;j++){
                currSum += arr[j];
                if(currSum == sum){
                    maxLength = Math.max(maxLength,j-i+1);
                }
            }
        }
        return maxLength;
    }
}

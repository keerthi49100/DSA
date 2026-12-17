package dp;

public class MaximumLengthofRepeatedSubArray {
    public static void main(String[] args) {
        int[] nums1 = {1,2,3,2,1};
        int[] nums2 = {3,2,1,4,7};
        System.out.println(findLength(nums1,nums2));
    }
    public static int findLength(int[] nums1, int[] nums2){
        int[][] dp = new int[nums1.length+1][nums2.length+1];
        int result = 0;
        for(int i = 1; i < dp.length; i++){
            for(int j = 1; j < dp[i].length; j++){
                if(nums1[i-1] == nums2[j-1]){
                    dp[i][j] = 1 + dp[i-1][j-1];
                    result = Math.max(result,dp[i][j]);
                }else{
                    dp[i][j] = 0;
                }
            }
        }
        return result;
    }
}

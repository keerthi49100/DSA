package dp;

import java.util.Arrays;

public class FindNumberOfLIS {
    public static void main(String[] args) {
        FindNumberOfLIS obj = new FindNumberOfLIS();
        System.out.println(obj.findNumberOfLis(new int[]{1,3,6,7,9,4,10,5,6}));
    }
    public int findNumberOfLis(int[] arr){
        int n = arr.length, maxLen = 1, res = 0;
        int[] lis = new int[n], count = new int[n];
        Arrays.fill(lis,1);
        Arrays.fill(count,1);
        for(int i = 1; i < n; i++){
            for(int j = 0; j < i; j++){
                if(arr[j] < arr[i]){
                    if(lis[i] < lis[j] + 1){
                        lis[i] = lis[j] + 1;
                        count[i] = count[j];
                    }else if(lis[i] == lis[j] + 1){
                        count[i] += count[j];
                    }
                }
            }
            maxLen = Math.max(maxLen,lis[i]);
        }
        for(int i = 0; i < n; i++){
            if(lis[i] == maxLen){
                res += count[i];
            }
        }
        return res;
    }
}

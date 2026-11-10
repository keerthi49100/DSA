package arrays;

public class MaxEvenOdd {
    public static void main(String[] args) {
        int[] arr = {1,2,3,6,8,9};
        System.out.println(maxEvenOddNaive(arr));
        System.out.println(maxEvenOdd(arr));
    }
    static int maxEvenOddNaive(int[] arr){
        int res = 1;
        for(int i = 0; i < arr.length; i++){
            int curr = 1;
            for(int j = i +1; j < arr.length; j++){
                if((arr[j]%2 == 0 && arr[j-1]%2==1) || (arr[j]%2 == 1 && arr[j-1]%2==0)){
                    curr++;
                }else{break;}
            }
            res = Math.max(res,curr);
        }
        return res;
    }
    static int maxEvenOdd(int[] arr){
        int res = 1, curr = 1;
        for(int i= 1; i < arr.length; i++){
            if((arr[i]%2 == 0 && arr[i-1]%2 == 1) || (arr[i]%2==1 && arr[i-1]%2==0)){
                curr++;
            }else{
                curr = 1;
            }
            res = Math.max(res,curr);
        }
        return res;
    }
}

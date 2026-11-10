package arrays;

public class PrintFreqInSortedArray {
    public static void main(String[] args) {
        int[] arr = {10,10,10,20,30,30,30,30,40,50,50};
        printFreqNaive(arr);
    }
    static void printFreqNaive(int[] arr){
        int freq = 1, i = 1;
        while(i < arr.length){
            while(i < arr.length && arr[i] == arr[i-1]){
                freq++;
                i+=1;
            }
            System.out.println(arr[i-1]+" "+freq);
            i++;
            freq = 1;
        }
        if(arr.length == 1 || arr[arr.length-1] != arr[arr.length-2]){
            System.out.println(arr[arr.length-1]+" "+1);
        }
    }
}

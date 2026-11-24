package hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class FrequenciesOfElements {
    public static void main(String[] args) {
        int[] arr = {23,49,92,98,149,49,23,92,98,49,49,23,90};
        printFrequencesNaive(arr);
        printFreqNaive(arr);
        printFreq(arr);
    }
    public static void printFreq(int[] arr){
        Map<Integer,Integer> freqMap = new HashMap<>();
        for(int a : arr){
            freqMap.put(a,freqMap.getOrDefault(a,0)+1);
        }
        for(Map.Entry<Integer,Integer> entry : freqMap.entrySet()){
            System.out.println(entry.getKey()+"-"+entry.getValue());
        }
    }
    public static void printFreqNaive(int[] arr){
        Arrays.sort(arr);
        int i = 0, j = 1, freq = 1;
        boolean printed = false;
        while(j < arr.length){
            if(arr[i] == arr[j]){
                freq++;
                i++;
                if(j == arr.length-1){
                    printed = true;
                }
            }else{
                System.out.println(arr[i]+"-"+freq);
                i++;
                freq = 1;
            }
            j++;
        }
        if(!printed) {
            System.out.println(arr[i] + "-" + freq);
        }
    }
    public static void printFrequencesNaive(int[] arr){
        for(int i = 0; i < arr.length; i++){
            boolean flag = false;
            for(int j = 0; j < i; j++){
                if(arr[i] == arr[j]){
                    flag = true;
                    break;
                }
            }
            if(flag){continue;}
            int freq = 1;
            for(int j = i +1; j < arr.length; j++){
                if(arr[i] == arr[j]){
                    freq++;
                }
            }
            System.out.println(arr[i]+"-"+freq);
        }
    }
}

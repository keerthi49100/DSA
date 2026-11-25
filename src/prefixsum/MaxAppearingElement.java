package prefixsum;

import java.util.HashMap;
import java.util.Map;

public class MaxAppearingElement {
    public static void main(String[] args) {
        int[] left = {1,2,3,4,5};
        int[] right = {2,3,4,5,6};
        System.out.println(maxAppearingNaive(left,right));
        System.out.println(maxAppear(left,right));
    }
    public static int maxAppearingNaive(int[] left, int[] right){
        Map<Integer,Integer> freqMap = new HashMap<>();
        for(int i = 0; i < left.length; i++){
            for(int j = left[i]; j <= right[i]; j++){
                freqMap.put(j,freqMap.getOrDefault(j,0)+1);
            }
        }
        int maxAppearing = 0, result = -1;
        for(Map.Entry<Integer,Integer> entry : freqMap.entrySet()){
            if(maxAppearing < entry.getValue()){
                maxAppearing = entry.getValue();
                result = entry.getKey();
            }
        }
        return result;
    }

    public static int maxAppear(int[] left, int[] right){
        int[] freq = new int[101];
        for(int i = 0; i < left.length; i++){
            freq[left[i]]++;
            freq[right[i]+1]--;
        }
        int result = 0;
        for(int i = 1; i < freq.length; i++){
            freq[i] = freq[i-1] + freq[i];
            if(freq[i] > freq[result]){
                result = i;
            }
        }
        return result;
    }
}

package heap;

import java.util.*;

public class KTopFrequentElements {
    public static void main(String[] args) {
        int[] arr = {10,20,49,49,49,98,23,92,23,92,98};
        printKFrequentElements(arr,4);
    }
    static void printKFrequentElementsNaive(int[] arr, int k){
        Map<Integer,Integer> freqMap = new HashMap<>();
        for(int a : arr){
            freqMap.put(a,freqMap.getOrDefault(a,0)+1);
        }
        List<Map.Entry<Integer,Integer>> result = new ArrayList<>(arr.length);
        result.addAll(freqMap.entrySet());
        result.sort(new MyCmp());
        for(int i = 0; i < k; i++){
            System.out.print(result.get(i).getKey()+" ");
        }
    }
    static void printKFrequentElementsNaive2(int[] arr, int k){
        Map<Integer,Integer> freqMap = new HashMap<>();
        for(int a : arr){
            freqMap.put(a,freqMap.getOrDefault(a,0)+1);
        }
        PriorityQueue<Map.Entry<Integer,Integer>> pq = new PriorityQueue<>(new MyCmp());
        for(Map.Entry<Integer,Integer> entry : freqMap.entrySet()){
            pq.offer(entry);
        }
        for(int i = 0; i < k; i++){
            System.out.print(pq.poll().getKey()+" ");
        }
    }
    static void printKFrequentElementsEfficientTime(int[] arr, int k){
        Map<Integer,Integer> freqMap = new HashMap<>();
        for(int a : arr){
            freqMap.put(a,freqMap.getOrDefault(a,0)+1);
        }
        List<List<Integer>> result = new ArrayList<>(arr.length);
        for(int i = 0; i < arr.length; i++){
            result.add(new ArrayList<>());
        }
        for(Map.Entry<Integer,Integer> entry : freqMap.entrySet()){
            result.get(entry.getValue()).add(entry.getKey());
        }
        int count = 0;
        for(int i = arr.length-1; i >= 0; i--){
            for(int x : result.get(i)){
                System.out.print(x +" ");
                count++;
                if(count == k){return;}
            }
        }
    }
    static void printKFrequentElements(int[] arr, int k){
        Map<Integer,Integer> freqMap = new HashMap<>();
        for(int a : arr){
            freqMap.put(a,freqMap.getOrDefault(a,0)+1);
        }
        List<List<Integer>> result = new ArrayList<>(arr.length);
        for(int i = 0; i < arr.length; i++){
            result.add(new ArrayList<>());
        }
        for(int i = 0; i < arr.length; i++){
            int f = freqMap.get(arr[i]);
            if(f != -1){
                result.get(f).add(arr[i]);
                freqMap.put(arr[i],-1);
            }
        }
        int count = 0;
        for(int i = arr.length-1; i >= 0; i--){
            for(int x : result.get(i)){
                System.out.print(x +" ");
                count++;
                if(count == k){return;}
            }
        }
    }
}

class MyCmp implements Comparator<Map.Entry<Integer,Integer>>{
    public int compare(Map.Entry<Integer,Integer> entry1, Map.Entry<Integer,Integer> entry2){
        if(entry1.getValue() == entry2.getValue()){
            return Integer.compare(entry1.getKey(),entry2.getKey());
        }else{
            return Integer.compare(entry2.getValue(),entry1.getValue());
        }
    }
}

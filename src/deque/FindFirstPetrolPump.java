package deque;

import java.util.ArrayDeque;
import java.util.Deque;

public class FindFirstPetrolPump {
    public static void main(String[] args) {
        int[] petrol = {50,10,60,100};
        int[] dist = {30,20,100,10};
        System.out.println(firstPetrolPumpNaive(petrol,dist));
        System.out.println(firstPetrolPump(petrol,dist));
    }
    static int firstPetrolPumpNaive(int[] petrol, int[] dist){
        for(int start = 0; start < petrol.length; start++){
            int currPetrol = 0;
            int end = start;
            while(true){
                currPetrol += petrol[end] - dist[end];
                if(currPetrol <= 0){break;}
                end = (end+1)%petrol.length;
                if(start == end){
                    return end+1;
                }
            }
        }
        return -1;
    }
    static int firstPetrolPump(int[] petrol, int[] dist){
        Deque<Integer> dq = new ArrayDeque<>();
        int start = 0, currPetrol = 0, prevPetrol = 0;
        for(int i = 0; i < petrol.length; i++){
            currPetrol += petrol[i] - dist[i];
            if(currPetrol < 0){
                start = i+1;
                prevPetrol += currPetrol;
                currPetrol = 0;
            }
        }
        return (currPetrol+prevPetrol) >= 0?start+1:-1;
    }
}

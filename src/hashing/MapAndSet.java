package hashing;

import java.util.*;

public class MapAndSet {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set.add("Keerthi");
        set.add("Rajamouli");
        set.add("NTR");
        System.out.println(set.contains("Rajamouli"));
        System.out.println(set);
        Iterator<String> iterator = set.iterator();
        while(iterator.hasNext()){
            System.out.print(iterator.next()+" ");
        }
        System.out.println();
        for(String s : set){
            System.out.print(s+" ");
        }
        System.out.println();
        Map<Integer,String> map = new HashMap<>();
        map.put(1,"Rajamouli");
        map.put(2,"Keerthi");
        map.put(3,"Mahesh");
        map.put(4,"NTR");
        map.put(5,"Ram");
        map.put(6,"Prabhas");
        map.put(7,"Arjun");
        System.out.println(map.containsKey("Rajamouli"));
        for(Map.Entry<Integer,String> entry : map.entrySet()){
            System.out.print(entry.getKey()+"-"+entry.getValue()+" ");
        }
        System.out.println();
        map.remove(5);
        System.out.println(map);
        System.out.println(map.containsKey(5));
        System.out.println(map.get(5));
    }
}

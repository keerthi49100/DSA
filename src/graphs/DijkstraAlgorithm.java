package graphs;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class DijkstraAlgorithm {

    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj, int src){
        int V = adj.size();
        PriorityQueue<int[]> pq = new PriorityQueue<>(V,(a,b)->Integer.compare(a[0],b[0]));
        ArrayList<Integer> dist = new ArrayList<>(V);
        for(int i = 0; i < V; i++){
            dist.add(Integer.MAX_VALUE);
        }
        dist.set(src,0);
        pq.offer(new int[]{0,src});
        while(!pq.isEmpty()){
            int d = pq.peek()[0];
            int u = pq.peek()[1];
            pq.poll();
            if(d > dist.get(u)){continue;}
            for(ArrayList<Integer> neighbor : adj.get(u)){
                int v = neighbor.get(0);
                int wt = neighbor.get(1);
                if(dist.get(v) > d + wt){
                    dist.set(v,d+wt);
                    pq.offer(new int[]{dist.get(v),v});
                }
            }
        }
        return dist;
    }
}

package graphs;

import java.util.ArrayList;
import java.util.List;

public class BellmanForddAlgorithm {

    public List<Integer> shortestPath(int V, int[][] edges, int src){
        List<Integer> dist = new ArrayList<>(V);
        for(int i = 0; i < V; i++){
            dist.add(Integer.MAX_VALUE);
        }
        dist.set(src,0);
        for(int i = 0; i < V; i++){
            for(int[] edge : edges){
                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];
                if(dist.get(u) != Integer.MAX_VALUE) {
                    if (dist.get(v) > dist.get(u) + wt){
                        if(i == V-1){
                            dist = new ArrayList<>();
                            dist.add(Integer.MIN_VALUE);
                            return dist;
                        }
                        dist.set(v, dist.get(u) + wt);
                    }
                }
            }
        }
        return dist;
    }
}

package graphs;

import java.util.List;
import java.util.PriorityQueue;

public class PrimsAlgorithm {

    public int findMST(int V, List<List<Edge>> adj){
        boolean[] visited = new boolean[V];
        PriorityQueue<int[]> pq = new PriorityQueue<>(V,(a,b)->Integer.compare(a[1],b[1]));
        int mstWeight = 0;
        pq.offer(new int[]{0,0});
        while(!pq.isEmpty()){
            int[] node = pq.poll();
            int u = node[0];
            int wt = node[1];
            if(visited[u]){continue;}
            visited[u] = true;
            mstWeight += wt;
            for(Edge edge : adj.get(u)){
                if(!visited[edge.target]){
                    pq.offer(new int[]{edge.target,edge.weight});
                }
            }
        }
        return mstWeight;
    }
}
class Edge{
    int target, weight;
    public Edge(int target, int weight){
        this.target = target;
        this.weight = weight;
    }
}

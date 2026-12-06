package graphs;

import java.util.*;

public class KruskalsAlgorithm {
    int[] parent, rank;
    public int findMST(int V, GraphEdge[] edges){
        Arrays.sort(edges);
        parent = new int[V];
        rank = new int[V];
        for(int i = 0; i < V; i++){
            parent[i] = i;
        }
        int mstWeight = 0;
        for(int i = 0, s = 0; s < V-1; i++){
            GraphEdge edge = edges[i];
            int x = find(edge.src);
            int y = find(edge.dest);
            if(x!=y){
                s++;
                mstWeight += edge.wt;
                union(x,y);
            }
        }
        return mstWeight;
    }
    public int find(int x){
        if(x == parent[x]){return x;}
        parent[x] = find(parent[x]);
        return parent[x];
    }
    public void union(int x, int y){
        int x_rep = find(x);
        int y_rep = find(y);
        if(x_rep == y_rep){return;}
        if(rank[x_rep] < rank[y_rep]){
            parent[x_rep] = y_rep;
        }else if(rank[x_rep] > rank[y_rep]){
            parent[y_rep] = x_rep;
        }else{
            parent[y_rep] = x_rep;
            rank[x_rep]++;
        }
    }
}
class GraphEdge implements Comparable<GraphEdge>{
    int src, dest, wt;
    public GraphEdge(int src, int dest, int wt){
        this.src = src;
        this.dest = dest;
        this.wt = wt;
    }

    @Override
    public int compareTo(GraphEdge e) {
        return Integer.compare(this.wt,e.wt);
    }
}

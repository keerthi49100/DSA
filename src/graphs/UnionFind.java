package graphs;

public class UnionFind {
    int[] parent;
    public UnionFind(int n){
        parent = new int[n];
        for(int i = 0;i < n; i++){
            parent[i] = i;
        }
    }
    public int find(int x){
        if(x == parent[x]){return x;}
        return find(parent[x]);
    }
    public void union(int x, int y){
        int x_rep = find(x);
        int y_rep = find(y);
        if(x_rep == y_rep){return;}
        parent[y_rep] = x_rep;
    }
}

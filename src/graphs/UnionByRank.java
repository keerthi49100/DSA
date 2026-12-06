package graphs;

public class UnionByRank {
    int[] parent, rank;
    public UnionByRank(int n){
        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i < n; i++){
            parent[i] = i;
        }
    }
    public int find(int x){
        if(x == parent[x]){return x;}
        return find(parent[x]);
    }
    public void unionByRank(int x, int y){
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

package graphs;

public class FindByPathCompressionUnionByRank {
    int[] parent, rank;
    public FindByPathCompressionUnionByRank(int n){
        parent = new int[n];
        rank = new int[n];
        for(int i = 0; i < n; i++){
            parent[i] = i;
        }
    }
    public int findBYPathCompression(int x){
        if(x == parent[x]){return x;}
        parent[x] = findBYPathCompression(parent[x]);
        return parent[x];
    }
    public void unionByRank(int x, int y){
        int x_rep = findBYPathCompression(x);
        int y_rep = findBYPathCompression(y);
        if(x_rep == y_rep){return;}
        if(rank[x_rep] < rank[y_rep]){parent[x_rep] = y_rep;}
        else if(rank[x_rep] > rank[y_rep]){parent[y_rep] = x_rep;}
        else{
            parent[y_rep] = x_rep;
            rank[x_rep]++;
        }
    }
}

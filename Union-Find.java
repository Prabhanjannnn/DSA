static class DisjointSet{
    int n;
    static int[] parent, size;

    DisjointSet(int n){
        this.n = n;
        parent = new int[n];
        size = new int[n];
        for(int i=0;i<n;i++){
            size[i] = 1;
            parent[i] = i;
        }
    }

    int findParent(int node){
        if(node == parent[node])return node;
        parent[node] = findParent(parent[node]);
        return parent[node];
    }

    void union(int a, int b){
        int parentA = findParent(a);
        int parentB = findParent(b);
        
        if(parentA == parentB)return; // Belong to the same component
        else if(size[parentA] < size[parentB]){// Attach teh smaller component to the bigger one
            size[parentB] += size[parentA];
            parent[parentA] = parentB;
        }
        else{
            size[parentA] += size[parentB];
            parent[parentB] = parentA;
        }
    }
}

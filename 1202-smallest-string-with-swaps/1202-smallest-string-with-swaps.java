class Solution {
    class DSU{
        int n;
        int[] parent;
        int[] rank;
        DSU(int n){
            this.n=n;
            parent=new int[n];
            rank=new int[n];
            for(int i=0;i<n;i++){
                parent[i]=i;
            }
        }
        int findParent(int node){
            if(parent[node]==node){
                return node;
            }
            return parent[node]=findParent(parent[node]);
        }
        void unionByRank(int u,int v){
            int uPU=findParent(u);
            int uPV=findParent(v);
            if(uPU==uPV){
                return;
            }
            if(rank[uPU]<rank[uPV]){
                parent[uPU]=uPV;
            }else if(rank[uPV]<rank[uPU]){
                parent[uPV]=uPU;
            }else{
                parent[uPU]=uPV;
                rank[uPU]++;
            }
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        DSU dsu=new DSU(n);
        for(int i=0;i<pairs.size();i++){
            dsu.unionByRank(pairs.get(i).get(0),pairs.get(i).get(1));
        }
        Map<Integer, PriorityQueue<Character>> groups = new HashMap<>();
        for (int i=0;i<n;i++){
            int root=dsu.findParent(i);
            groups.computeIfAbsent(root, k -> new PriorityQueue<>());
            groups.get(root).offer(s.charAt(i));
        }

        StringBuilder result = new StringBuilder(n);
        for(int i=0;i<n;i++){
            int root=dsu.findParent(i);
            result.append(groups.get(root).poll());
        }

    return result.toString();
    }
}
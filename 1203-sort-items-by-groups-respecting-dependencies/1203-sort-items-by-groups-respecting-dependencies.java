class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i=0;i<n;i++){
            if(group[i]==-1){
                group[i]=m++;
            }
        }
        ArrayList<Integer>[] itemGraph=new ArrayList[n];
        int[] itemInDegree=new int[n];
        for(int i=0;i<n;i++){
            itemGraph[i]=new ArrayList<>();
        }
        ArrayList<Integer>[] groupGraph=new ArrayList[m];
        int[] groupInDegree=new int[m];
        for(int i=0;i<m;i++){
            groupGraph[i]=new ArrayList<>();
        }
        for(int i=0;i<beforeItems.size();i++){
            for(int node:beforeItems.get(i)){
                itemGraph[node].add(i);
                itemInDegree[i]++;
                if(group[i]!=group[node]){
                    int prevItemGroup=group[node];
                    int curItemGroup=group[i];
                    groupGraph[prevItemGroup].add(curItemGroup);
                    groupInDegree[curItemGroup]++;
                }
            }
        }
        HashMap<Integer,List<Integer>> groupToItem=new HashMap<>();
        List<Integer> itemOrder=topoSort(itemGraph,itemInDegree);
        List<Integer> groupOrder=topoSort(groupGraph,groupInDegree);
        if(itemOrder.size()!=n || groupOrder.size()!=m){
            return new int[0];
        }
        for(int item:itemOrder){
            int itemGroup=group[item];
            groupToItem.computeIfAbsent(itemGroup,k->new ArrayList<>()).add(item);
        }
        List<Integer> res=new ArrayList<>();
        for(int g:groupOrder){
            for(int node:groupToItem.getOrDefault(g,Collections.emptyList())){
                res.add(node);
            }
        }
        int[] ans=new int[res.size()];
        for(int i=0;i<res.size();i++){
            ans[i]=res.get(i);
        }
        return ans;
    }
    ArrayList<Integer> topoSort(ArrayList<Integer>[] adj,int[] inDegree){
        ArrayList<Integer> res=new ArrayList<>();
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<inDegree.length;i++){
            if(inDegree[i]==0){
                dq.offer(i);
                res.add(i);
            }
        }
        while(!dq.isEmpty()){
            int node=dq.poll();
            for(int neigh:adj[node]){
                inDegree[neigh]--;
                if(inDegree[neigh]==0){
                    res.add(neigh);
                    dq.offer(neigh);
                }
            }
        }
        for(int i:inDegree){
            if(i!=0){
                return new ArrayList<>();
            }
        }
        return res;
    }
}
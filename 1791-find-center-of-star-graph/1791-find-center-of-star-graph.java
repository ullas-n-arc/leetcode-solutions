class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int[] count=new int[n+2];
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[0].length;j++){
                count[edges[i][j]]++;
            }
        }
        int ans=1;
        for(int i=1;i<n+2;i++){
            if(count[i]>count[ans]){
                ans=i;
            }
        }
        return ans;
    }
}
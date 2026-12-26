class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[100];
        for(int n:bulbs){
            arr[n-1]=(arr[n-1]+1)%2;
        }
        List<Integer> res =new ArrayList<>();
        for(int i=0;i<100;i++){
            if(arr[i]%2!=0){
                res.add(i+1);
            }
        }
        return res;
    }
}
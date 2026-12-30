class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count=0;
        Map<String,Integer> uniq=new HashMap<>();
        for(String str: arr){
            uniq.put(str,uniq.getOrDefault(str,0)+1);
        }
        for(String str:arr){
            if(uniq.get(str)==1){
                count++;
                if(count==k) return str;
            }
        }
        return "";
    }
}
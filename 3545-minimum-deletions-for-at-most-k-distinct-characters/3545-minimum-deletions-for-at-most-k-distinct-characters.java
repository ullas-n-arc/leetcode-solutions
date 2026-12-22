class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        if(map.size()<=k){
            return 0;
        }
        int ops=0;
        while(map.size()>k){
            int min=Integer.MAX_VALUE;
            char key='a';
            for(Map.Entry<Character,Integer> entry:map.entrySet()){
                if(entry.getValue()<min){
                    min=entry.getValue();
                    key=entry.getKey();
                }
            }
            map.remove(key);
            ops+=min;
        }
        return ops;
    }
}
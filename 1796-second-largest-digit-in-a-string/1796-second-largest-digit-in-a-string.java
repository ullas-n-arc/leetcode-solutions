class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int ans=-1;
        for(char ch:s.toCharArray()){
            if(ch>='0'&&ch<='9'){
                int num=ch-'0';
                if(num>max){
                    ans=max;
                    max=num;
                }else if(num>ans&&num<max){
                    ans=num;
                }
            }
        }
        return ans;
    }
}
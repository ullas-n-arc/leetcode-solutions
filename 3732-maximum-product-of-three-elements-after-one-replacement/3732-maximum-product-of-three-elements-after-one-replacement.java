class Solution {
    public long maxProduct(int[] nums) {
        int max1=0;
        int max2=0;
        for(int num:nums){
            int cur=Math.abs(num);
            if(cur>max1){
                max2=max1;
                max1=cur;
            }else if(cur>max2){
                max2=cur;
            }
        }
        return (long)max1*max2*1_00000;
    }
}
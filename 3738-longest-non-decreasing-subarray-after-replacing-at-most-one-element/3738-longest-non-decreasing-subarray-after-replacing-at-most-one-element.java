class Solution {
    public int longestSubarray(int[] nums) {
        int ans = 1;
        int n = nums.length;
        int prevStart = -1;
        int prevEnd = -1;
        int i = 0;
        while (i < n) {
            int start = i;
            while (i + 1 < n && nums[i + 1] >= nums[i]) {
                i++;
            }
            int r = i - start + 1;
            ans = Math.max(ans, r);
            if (prevStart != -1) {
                int l = prevEnd - prevStart + 1;
                ans = Math.max(ans, Math.max(l + 1, r + 1));
                boolean dropLeft = l == 1 || nums[prevEnd - 1] <= nums[start];
                boolean dropRight = r > 1 && nums[start + 1] >= nums[prevEnd];
                if (dropLeft || dropRight) {
                    ans = Math.max(ans, i - prevStart + 1);
                }
            }
            prevStart = start;
            prevEnd = i;
            i++;
        }
        return ans;
    }
}
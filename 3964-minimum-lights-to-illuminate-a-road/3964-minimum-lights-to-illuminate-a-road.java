class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int diff[] = new int[n + 1];

        for(int i = 0; i < n; i++){
            if(lights[i] > 0){
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]) + 1;

                diff[l]++;
                diff[r]--;
            }
        }

        int arr[] = new int[n];
        int activeLights = 0;

        for(int i = 0; i < n; i++){
            activeLights += diff[i];

            if(activeLights > 0){
                arr[i] = 1;
            }
        }

        int extra = 0;

        for(int i = 0; i < n; i++){
            if(arr[i] == 0){
                extra++;
                i += 2;
            }
        }

        return extra;
    }
}
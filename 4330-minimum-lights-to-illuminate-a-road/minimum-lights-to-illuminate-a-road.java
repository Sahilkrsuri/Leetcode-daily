class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        int[] diff = new int[n + 1];
        boolean[] visible = new boolean[n];

        // Step 1: Mark existing bulb coverage using Difference Array
        for(int i = 0; i < n; i++) {

            if(lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Calculate prefix sum
        int count = 0;

        for(int i = 0; i < n; i++) {

            count += diff[i];

            if(count > 0) {
                visible[i] = true;
            }
        }

        // Step 3: Greedily install additional bulbs
        int ans = 0;

        for(int i = 0; i < n; i++) {

            if(!visible[i]) {

                // Place bulb as far right as possible
                int pos = Math.min(i + 1, n - 1);

                ans++;

                // Mark newly illuminated positions
                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);

                for(int j = left; j <= right; j++) {
                    visible[j] = true;
                }
            }
        }

        return ans;
    }
}
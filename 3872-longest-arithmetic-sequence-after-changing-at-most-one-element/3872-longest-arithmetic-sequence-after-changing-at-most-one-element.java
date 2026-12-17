class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        if (n <= 2) {
            return n;
        }

        int m = n - 1;

        // Step 1: Create difference array
        int[] diff = new int[m];

        for (int i = 0; i < m; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        // Step 2: Calculate equal differences from left
        int[] left = new int[m];

        left[0] = 1;

        int maxRun = 1;

        for (int i = 1; i < m; i++) {

            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }

            maxRun = Math.max(maxRun, left[i]);
        }

        // Step 3: Calculate equal differences from right
        int[] right = new int[m];

        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {

            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 4: Maximum length without changing
        // or by changing an endpoint
        int ans = Math.min(n, maxRun + 2);

        // Step 5: Try changing each internal element
        for (int k = 1; k < n - 1; k++) {

            int sum = diff[k - 1] + diff[k];

            int p = (k >= 2) ? left[k - 2] : 0;

            int q = (k + 1 < m) ? right[k + 1] : 0;

            // Extend from left side
            if (p > 0 && sum == 2 * diff[k - 2]) {
                ans = Math.max(ans, p + 3);
            }

            // Extend from right side
            if (q > 0 && sum == 2 * diff[k + 1]) {
                ans = Math.max(ans, q + 3);
            }

            // Extend from both sides
            if (p > 0 && q > 0 &&
                diff[k - 2] == diff[k + 1] &&
                sum == 2 * diff[k - 2]) {

                ans = Math.max(ans, p + q + 3);
            }
        }

        return Math.min(ans, n);
    }
}
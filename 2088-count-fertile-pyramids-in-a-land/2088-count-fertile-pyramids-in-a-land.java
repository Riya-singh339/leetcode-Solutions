class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;

        // Normal pyramids (bottom to top)
        int[] prev = new int[n];

        for (int i = m - 1; i >= 0; i--) {
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {

                    int left = (j > 0) ? prev[j - 1] : 0;
                    int mid = prev[j];
                    int right = (j < n - 1) ? prev[j + 1] : 0;

                    curr[j] = 1 + Math.min(left,
                                  Math.min(mid, right));

                    ans += curr[j] - 1;
                }
            }

            prev = curr;
        }

        // Inverse pyramids (top to bottom)
        prev = new int[n];

        for (int i = 0; i < m; i++) {
            int[] curr = new int[n];

            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {

                    int left = (j > 0) ? prev[j - 1] : 0;
                    int mid = prev[j];
                    int right = (j < n - 1) ? prev[j + 1] : 0;

                    curr[j] = 1 + Math.min(left,
                                  Math.min(mid, right));

                    ans += curr[j] - 1;
                }
            }

            prev = curr;
        }

        return ans;
    }
}
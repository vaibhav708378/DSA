
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                // Find the top-left corner of a farmland group
                if (land[i][j] == 1) {

                    int r2 = i;
                    int c2 = j;

                    // Find bottom-right column
                    while (c2 < n && land[i][c2] == 1) {
                        c2++;
                    }

                    // Find bottom-right row
                    while (r2 < m && land[r2][j] == 1) {
                        r2++;
                    }

                    // Last valid row and column
                    r2--;
                    c2--;

                    result.add(new int[]{i, j, r2, c2});

                    // Mark this farmland group as visited
                    for (int r = i; r <= r2; r++) {
                        for (int c = j; c <= c2; c++) {
                            land[r][c] = 0;
                        }
                    }
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}

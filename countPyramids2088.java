
class CountPyramidsSolution {
    int count = 0;

    void up(int[][] grid, int i, int j) {
        int flag = 1;

        for (int r = i - 1; r >= 0; r--) {
            int start = j - flag;
            int end = j + flag;

            for (int c = start; c <= end; c++) {
                if (c < 0 || c >= grid[r].length || grid[r][c] == 0)
                    return;

            }

            count++;
            flag++;
        }
    }

    void down(int[][] grid, int i, int j) {
        int flag = 1;

        for (int r = i + 1; r < grid.length; r++) {
            int start = j - flag;
            int end = j + flag;

            for (int c = start; c <= end; c++) {
                if (c < 0 || c >= grid[r].length || grid[r][c] == 0)
                    return;

            }

            count++;
            flag++;
        }
    }

    public int countPyramids(int[][] grid) {
        count = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 1) {
                    up(grid, i, j);
                    down(grid, i, j);
                }
            }
        }

        return count;
    }
}

public class countPyramids2088 {
    public static void main(String[] args) {
        int[][] grid = {
                { 1, 1, 1, 1, 0 },
                { 1, 1, 1, 1, 1 },
                { 1, 1, 1, 1, 1 },
                { 0, 1, 0, 0, 1 }
        };

        CountPyramidsSolution sol = new CountPyramidsSolution();
        System.out.println(sol.countPyramids(grid));
    }
}

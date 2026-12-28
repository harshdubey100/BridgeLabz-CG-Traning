package DAY_23_Dec_2026;

public class Terrain_Map_Saddle_Point_Lookout_Spotter {
    public static void main(String[] args) {
        int[][] grid = {{3, 7, 8}, {9, 11, 13}, {15, 16, 17}};

        int row = grid.length;
        int col = grid[0].length;
        boolean found = false;

        for (int r = 0; r < row; r++) {
            int minCol = 0; // storing the index
            for (int c = 1; c < col; c++) {
                if (grid[r][c] < grid[r][minCol]) {
                    minCol = c;
                }
            }

            int c = grid[r][minCol];
            boolean isColMax = true;
            for (int i = 0; i < row; i++) {
                if (grid[i][minCol] > c) {
                    isColMax = false;
                    break;
                }
            }

            if (isColMax) {
                System.out.println("Saddle Point: " + c + " at (Row " + (r + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point found");
        }
    }
}
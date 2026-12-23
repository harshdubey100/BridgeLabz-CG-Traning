package DAY_23_Dec_2026;

import java.util.*;

public class Spiral_Clockwise_3x3_Warehouse_Shelf_Walk {
    public static void main(String[] args) {
        int[][] grid = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9}};

        List<Integer> list = new ArrayList<>();
        int top = 0;
        int bottom = grid.length - 1;
        int left = 0;
        int right = grid[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int c = left; c <= right; c++){
                list.add(grid[top][c]);
            }
            top++;

            for (int r = top; r <= bottom; r++){
                list.add(grid[r][right]);
            }
            right--;

            for (int c = right; c >= left; c--){
                list.add(grid[bottom][c]);
            }
            bottom--;

            for (int r = bottom; r >= top; r--){
                list.add(grid[r][left]);
            }
            left++;
        }

        System.out.println("Spiral Order: " + list);
    }
}
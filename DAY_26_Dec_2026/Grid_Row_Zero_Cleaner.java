package DAY_26_Dec_2026;

public class Grid_Row_Zero_Cleaner {
    public static void main(String[] args) {
        int[][] arr = { {1, 1, 1}, {1, 0, 1}, {1, 1, 1} };

        int[] row = new int[3];
        int[] col = new int[3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (arr[i][j] == 0) {
                    row[i] = 1;
                    col[j] = 1;
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (row[i] == 1 || col[j] == 1) {
                    arr[i][j] = 0;
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}

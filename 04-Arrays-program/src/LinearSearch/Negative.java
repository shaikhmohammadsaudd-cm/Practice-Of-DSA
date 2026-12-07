package LinearSearch;

public class Negative {
    static void main(String[] args) {
        int[][] grid = new int[][]{{4, 3, 2, -1},
                {3, 2, 1, -1},
                {1, 1, -1, -2},
                {-1, -1, -2, -3}};
        System.out.println(countNegatives(grid));
    }
    static int countNegatives(int[][] grid) {
        int count = 0;
        for (int[] ints : grid) {
            for (int j = 0; j < ints.length; j++) {
                if (ints[j] < 0) {
                    count++;
                }
            }
        }
        return count;
    }
}

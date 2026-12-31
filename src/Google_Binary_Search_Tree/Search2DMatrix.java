package Google_Binary_Search_Tree;

public class Search2DMatrix {
    public static void main(String[] args) {
        int[][] matrix = {
                {1,  2,  3,  4},
                {5,  6,  7,  8},
                {9, 10, 11, 12}
        };
        // find rows
        int rows = matrix.length;
        System.out.println(rows);

        // find cols
        int cols = matrix[0].length;
        System.out.println(cols);
    }
}

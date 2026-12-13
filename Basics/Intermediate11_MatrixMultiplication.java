import java.util.Arrays;

public class Intermediate11_MatrixMultiplication {
    static int[][] multiply(int[][] first, int[][] second) {
        if (first.length == 0 || second.length == 0 || first[0].length != second.length) {
            throw new IllegalArgumentException("Incompatible matrix dimensions");
        }
        int[][] product = new int[first.length][second[0].length];
        for (int row = 0; row < first.length; row++) {
            for (int column = 0; column < second[0].length; column++) {
                for (int index = 0; index < second.length; index++) {
                    product[row][column] += first[row][index] * second[index][column];
                }
            }
        }
        return product;
    }

    public static void main(String[] args) {
        int[][] first = {{1, 2, 3}, {4, 5, 6}};
        int[][] second = {{7, 8}, {9, 10}, {11, 12}};
        for (int[] row : multiply(first, second)) System.out.println(Arrays.toString(row));
    }
}
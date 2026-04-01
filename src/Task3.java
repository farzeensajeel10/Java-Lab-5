public class Task3
{
    public static void main(String[] args) {
        int[][] matrix = new int[10][10];
        int sum = 0;


        for (int i = 0; i < matrix.length; i++) {
            matrix[i][i] = i;
            sum += i;
        }


        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%3d", val);
            }
            System.out.println();
        }

        System.out.println("Sum of diagonal: " + sum);
    }
}

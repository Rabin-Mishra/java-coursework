import java.util.Arrays;

public class Arrays1 {
    public static void main(String[] args) {
        // One-dimensional array
        int[] marks = {78, 92, 65, 88, 71};
        System.out.println("Length = " + marks.length);
        System.out.println("First = " + marks[0] + ", Last = " + marks[marks.length - 1]);

        int total = 0, max = marks[0];
        for (int m : marks) {
            total += m;
            if (m > max) max = m;
        }
        double avg = total / (double) marks.length;
        System.out.println("Total = " + total + ", Average = " + avg + ", Max = " + max);

        Arrays.sort(marks);                         // java.util.Arrays helper
        System.out.println("Sorted = " + Arrays.toString(marks));

        // Two-dimensional array (matrix): 2 rows x 3 columns
        int[][] matrix = { {1, 2, 3}, {4, 5, 6} };
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                System.out.print(matrix[r][c] + " ");
            }
            System.out.println();
        }

        String[] names = new String[3];             // default values: null
        double[] cg = new double[2];                // default values: 0.0
        System.out.println(names[0] + " " + cg[1]);
    }
}

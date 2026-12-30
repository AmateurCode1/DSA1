import java.util.*;

public class ZigZagTraverse2DMatrix {

	
		public static int[] zigZagTraverse(int[][] matrix) {
			if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
				return new int[0];
			}

			int rows = matrix.length;
			int columns = matrix[0].length;
			int[] result = new int[rows * columns];
			int index = 0;

			for (int diagonal = 0; diagonal < rows + columns - 1; diagonal++) {
				int firstRow = Math.max(0, diagonal - columns + 1);
				int lastRow = Math.min(rows - 1, diagonal);

				if (diagonal % 2 == 0) {
					for (int row = lastRow; row >= firstRow; row--) {
						result[index++] = matrix[row][diagonal - row];
					}
				} else {
					for (int row = firstRow; row <= lastRow; row++) {
						result[index++] = matrix[row][diagonal - row];
					}
				}
			}

			return result;
		}

	public static void main(String[] args) {
		int[][] matrix = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		System.out.println(Arrays.toString(zigZagTraverse(matrix)));
	}
}

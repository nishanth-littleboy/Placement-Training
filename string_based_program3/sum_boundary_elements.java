package stringlearning;

public class sum_boundary_elements {
	public static void main(String[] args) {
		int mat[][] = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		int rows = mat.length;
		int cols = mat[0].length;
		int sum = 0;
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
					sum = sum + mat[i][j];
				}
			}
		}
		System.out.println("Boundary Sum: " + sum);
	}
}

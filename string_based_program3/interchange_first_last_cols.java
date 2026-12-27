package stringlearning;

public class interchange_first_last_cols {
	public static void main(String[] args) {
		int mat[][] = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		int lastCol = mat[0].length - 1;
		for (int i = 0; i < mat.length; i++) {
			int temp = mat[i][0];
			mat[i][0] = mat[i][lastCol];
			mat[i][lastCol] = temp;
		}
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				System.out.print(mat[i][j] + " ");
			}
			System.out.println();
		}
	}
}

package stringlearning;

public class interchange_first_last_rows {
	public static void main(String[] args) {
		int mat[][] = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		int lastRow = mat.length - 1;
		for (int j = 0; j < mat[0].length; j++) {
			int temp = mat[0][j];
			mat[0][j] = mat[lastRow][j];
			mat[lastRow][j] = temp;
		}
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				System.out.print(mat[i][j] + " ");
			}
			System.out.println();
		}
	}
}

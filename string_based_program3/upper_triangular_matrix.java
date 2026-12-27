package stringlearning;

public class upper_triangular_matrix {
	public static void main(String[] args) {
		int mat[][] = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				if (j >= i) {
					System.out.print(mat[i][j] + " ");
				} else {
					System.out.print("0 ");
				}
			}
			System.out.println();
		}
	}
}

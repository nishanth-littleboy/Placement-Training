package stringlearning;

public class check_diagonal_matrix {
	public static void main(String[] args) {
		int mat[][] = {
			{4, 0, 0},
			{0, 7, 0},
			{0, 0, 9}
		};
		boolean isDiagonal = true;
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				if (i != j && mat[i][j] != 0) {
					isDiagonal = false;
					break;
				}
			}
		}
		if (isDiagonal) {
			System.out.println("Diagonal Matrix");
		} else {
			System.out.println("Not a Diagonal Matrix");
		}
	}
}

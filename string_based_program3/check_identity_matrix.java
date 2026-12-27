package stringlearning;

public class check_identity_matrix {
	public static void main(String[] args) {
		int mat[][] = {
			{1, 0, 0},
			{0, 1, 0},
			{0, 0, 1}
		};
		boolean isIdentity = true;
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				if (i == j && mat[i][j] != 1) {
					isIdentity = false;
					break;
				}
				if (i != j && mat[i][j] != 0) {
					isIdentity = false;
					break;
				}
			}
		}
		if (isIdentity) {
			System.out.println("Identity Matrix");
		} else {
			System.out.println("Not an Identity Matrix");
		}
	}
}

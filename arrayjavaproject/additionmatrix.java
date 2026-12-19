package arrayjavaproject;

import java.util.Scanner;

public class additionmatrix {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[][] a = new int[2][2];
		int[][] b = new int[2][2];
		int[][] sum = new int[2][2];

		System.out.println("Enter elements of matrix A (3x3):");
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < a[i].length; j++) {
				a[i][j] = sc.nextInt();
			}
		}

		System.out.println("Enter elements of matrix B (3x3):");
		for (int i = 0; i < b.length; i++) {
			for (int j = 0; j < b[i].length; j++) {
				b[i][j] = sc.nextInt();
			}
		}

		System.out.println("Sum of A and B:");
		for (int i = 0; i < sum.length; i++) {
			for (int j = 0; j < sum[i].length; j++) {
				sum[i][j] = a[i][j] + b[i][j];
				System.out.print(sum[i][j] + " ");
			}
			System.out.println();
		}

		sc.close();
	}
}
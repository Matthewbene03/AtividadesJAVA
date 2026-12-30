package application;

import java.util.Locale;
import java.util.Scanner;

public class Exerc12 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println(
				"Fazer um programa para ler dois números inteiros M e N, e depois ler uma matriz de M linhas por N colunas contendo números inteiros,\r\n"
						+ "podendo haver repetições. Em seguida, ler um número inteiro X que pertence à matriz. Para cada ocorrência de X, mostrar os valores à\r\n"
						+ "esquerda, acima, à direita e abaixo de X, quando houver, conforme exemplo.");

		int n = sc.nextInt();
		int m = sc.nextInt();

		int[][] mat = new int[n][m];

		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				mat[i][j] = sc.nextInt();
			}
		}

		System.out.print("Informe um numero para procurar na matriz: ");
		int x = sc.nextInt();

		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				if (mat[i][j] == x) {
					System.out.println("Position: (" + i + ", " + j + ")");
					if (i == 0) {
						if (j == 0) {
							System.out.println("Right: " + mat[i][j + 1]);
							System.out.println("Bown: " + mat[i + 1][j]);
						} else if (j == mat[i].length - 1) {
							System.out.println("Left: " + mat[i][j - 1]);
							System.out.println("Bown: " + mat[i + 1][j]);
						} else {
							System.out.println("Left: " + mat[i][j - 1]);
							System.out.println("Right: " + mat[i][j + 1]);
							System.out.println("Bown: " + mat[i + 1][j]);
						}
					} else if (i == mat.length - 1) {
						if (j == 0) {
							System.out.println("Right: " + mat[i][j + 1]);
							System.out.println("Up: " + mat[i - 1][j]);
						} else if (j == mat[i].length - 1) {
							System.out.println("Left: " + mat[i][j - 1]);
							System.out.println("Up: " + mat[i - 1][j]);
						} else {
							System.out.println("Left: " + mat[i][j - 1]);
							System.out.println("Right: " + mat[i][j + 1]);
							System.out.println("Up: " + mat[i - 1][j]);
						}
					} else {
						if (j == 0) {
							System.out.println("Up: " + mat[i - 1][j]);
							System.out.println("Right: " + mat[i][j + 1]);
							System.out.println("Bown: " + mat[i + 1][j]);
						} else if (j == mat[i].length - 1) {
							System.out.println("Up: " + mat[i - 1][j]);
							System.out.println("Left: " + mat[i][j - 1]);
							System.out.println("Bown: " + mat[i + 1][j]);
						} else {
							System.out.println("Up: " + mat[i - 1][j]);
							System.out.println("Left: " + mat[i][j - 1]);
							System.out.println("Bown: " + mat[i + 1][j]);
							System.out.println("Right: " + mat[i][j + 1]);
						}
					}
				}
			}
		}

		sc.close();
	}

}

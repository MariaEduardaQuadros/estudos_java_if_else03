/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que leia um número inteiro entre 0 e 100.
 * O programa deve converter esse número para sua forma por extenso.
 * 
 * Exemplo:
 * 0 → zero
 * 15 → quinze
 * 23 → vinte e três
 * 100 → cem
 */

package if_else;

import java.util.Scanner;

public class questao02 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);

		// Entrada do número
		System.out.print("Digite um número de 0 a 100: ");
		int numero = s.nextInt();

		// Saída por extenso
		System.out.println("Por extenso: " + porExtenso(numero));
	}

	// Método responsável por converter o número em texto
	public static String porExtenso(int num) {

		// Números de 0 a 9
		String[] unidades = {
			"zero", "um", "dois", "três", "quatro",
			"cinco", "seis", "sete", "oito", "nove"
		};

		// Números de 10 a 19
		String[] especiais = {
			"dez", "onze", "doze", "treze", "quatorze",
			"quinze", "dezesseis", "dezessete", "dezoito", "dezenove"
		};

		// Dezenas completas
		String[] dezenas = {
			"", "", "vinte", "trinta", "quarenta",
			"cinquenta", "sessenta", "setenta", "oitenta", "noventa"
		};

		// Até 9
		if (num < 10) {
			return unidades[num];

		// De 10 a 19
		} else if (num < 20) {
			return especiais[num - 10];

		// De 20 a 99
		} else if (num < 100) {
			if (num % 10 == 0) {
				return dezenas[num / 10];
			} else {
				return dezenas[num / 10] + " e " + unidades[num % 10];
			}

		// Caso especial 100
		} else if (num == 100) {
			return "cem";
		}

		return "Número fora do intervalo";
	}
}
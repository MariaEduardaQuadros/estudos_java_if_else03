/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que leia uma quantidade de dias de vida
 * de uma pessoa e converta esse valor em anos, meses e dias.
 * 
 * Considere:
 * - 1 ano = 365 dias
 * - 1 mês = 30 dias
 * 
 * O programa deve exibir o resultado formatado de forma adequada,
 * mostrando apenas as unidades que forem necessárias.
 */

package if_else;

import java.util.Scanner;

public class questao04 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		// Entrada total de dias
		System.out.println("Informe dias de vida:");
		int dias = s.nextInt();
		
		// Conversão para anos
		int anos = dias / 365;
		dias = dias % 365;
		
		// Conversão para meses
		int meses = dias / 30;
		dias = dias % 30;
		
		// Saída formatada com if/else
		if (anos > 0 && meses > 0 && dias > 0) {
			System.out.println("Você tem " + anos + " anos, " + meses + " meses e " + dias + " dias.");
			
		} else if (anos > 0 && meses > 0) {
			System.out.println("Você tem " + anos + " anos e " + meses + " meses.");
			
		} else if (anos > 0 && dias > 0) {
			System.out.println("Você tem " + anos + " anos e " + dias + " dias.");
			
		} else if (meses > 0 && dias > 0) {
			System.out.println("Você tem " + meses + " meses e " + dias + " dias.");
			
		} else if (anos > 0) {
			System.out.println("Você tem " + anos + " anos.");
			
		} else if (meses > 0) {
			System.out.println("Você tem " + meses + " meses.");
			
		} else if (dias > 0) {
			System.out.println("Você tem " + dias + " dias.");
			
		} else {
			System.out.println("Nenhum cálculo foi realizado.");
		}
	}
}
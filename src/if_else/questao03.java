/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que leia a idade de uma pessoa em anos, meses e dias.
 * Em seguida, converta essa idade totalmente para dias.
 * 
 * Considere:
 * - 1 ano = 365 dias
 * - 1 mês = 30 dias
 */

package if_else;

import java.util.Scanner;

public class questao03 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		// Entrada dos dados de idade
		System.out.println("Digite sua idade em anos:");
		int anos = s.nextInt();
		
		System.out.println("Digite os meses da sua idade:");
		int meses = s.nextInt();
		
		System.out.println("Digite os dias da sua idade:");
		int dias = s.nextInt();
		
		// Conversão total para dias
		int totalDias = (anos * 365) + (meses * 30) + dias;
		
		// Saída do resultado
		System.out.println("Sua idade em dias é: " + totalDias);
	}
}
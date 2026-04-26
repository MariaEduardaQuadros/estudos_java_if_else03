/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que leia três notas de um aluno.
 * O programa deve permitir ao usuário escolher entre:
 * 
 * [1] Média aritmética simples
 * [2] Média ponderada
 * 
 * Se for média aritmética, calcular a média simples das três notas.
 * Se for média ponderada, o usuário deve informar os pesos de cada nota
 * e o programa deve calcular a média ponderada.
 */

package if_else;

import java.util.Scanner;

public class questao01 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		// Entrada das notas
		System.out.println("Informe a primeira nota:");
		double nota1 = s.nextDouble();

		System.out.println("Informe a segunda nota:");
		double nota2 = s.nextDouble();

		System.out.println("Informe a terceira nota:");
		double nota3 = s.nextDouble();
		
		// Escolha do tipo de média
		System.out.println("Qual tipo de média deseja calcular? [1] Aritmética [2] Ponderada");
		int tipo = s.nextInt();
		
		// Estrutura condicional principal
		if (tipo == 1) {
			
			// Média aritmética simples
			double media = (nota1 + nota2 + nota3) / 3;
			System.out.println("Sua média aritmética é: " + media);

		} else if (tipo == 2) {
			
			// Entrada dos pesos
			System.out.println("Informe o peso da primeira nota:");
			double peso1 = s.nextDouble();
			
			System.out.println("Informe o peso da segunda nota:");
			double peso2 = s.nextDouble();
			
			System.out.println("Informe o peso da terceira nota:");
			double peso3 = s.nextDouble();
			
			// Cálculo da média ponderada
			double mediaPonderada = ((nota1 * peso1) + (nota2 * peso2) + (nota3 * peso3))
					/ (peso1 + peso2 + peso3);
			
			System.out.println("Sua média ponderada é: " + mediaPonderada);

		} else {
			System.out.println("Opção inválida!");
		}
	}
}
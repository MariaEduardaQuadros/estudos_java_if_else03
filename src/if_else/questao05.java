/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que leia três valores inteiros.
 * O programa deve permitir ao usuário escolher a forma de ordenação:
 * 
 * [1] Ordem crescente
 * [2] Ordem decrescente
 * 
 * O programa deve exibir os valores ordenados conforme a opção escolhida.
 */

package if_else;

import java.util.Scanner;

public class questao05 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		// Entrada dos valores
		System.out.println("Digite o primeiro valor:");
		int v1 = s.nextInt();
		
		System.out.println("Digite o segundo valor:");
		int v2 = s.nextInt();
		
		System.out.println("Digite o terceiro valor:");
		int v3 = s.nextInt();
		
		// Escolha da ordenação
		System.out.println("Como você deseja ordenar?");
		System.out.println("[1] Crescente");
		System.out.println("[2] Decrescente");
		int ordem = s.nextInt();
		
		// Variável auxiliar para troca
		int aux;
		
		// Ordenação crescente (método de troca)
		if (v1 > v2) {
			aux = v1;
			v1 = v2;
			v2 = aux;
		}
		
		if (v1 > v3) {
			aux = v1;
			v1 = v3;
			v3 = aux;
		}
		
		if (v2 > v3) {
			aux = v2;
			v2 = v3;
			v3 = aux;
		}
		
		// Saída conforme escolha do usuário
		if (ordem == 1) {
			System.out.println("Ordem crescente:");
			System.out.println(v1 + " " + v2 + " " + v3);
			
		} else if (ordem == 2) {
			System.out.println("Ordem decrescente:");
			System.out.println(v3 + " " + v2 + " " + v1);
			
		} else {
			System.out.println("Opção inválida!");
		}
	}
}
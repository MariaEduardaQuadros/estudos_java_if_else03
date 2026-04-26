/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que leia dois pontos no plano cartesiano:
 * (x1, y1) e (x2, y2).
 * 
 * O programa deve calcular a distância entre esses dois pontos utilizando a fórmula:
 * 
 * d = √[(x2 - x1)² + (y2 - y1)²]
 * 
 * Caso os valores sejam inválidos (x1 > x2), o programa deve exibir uma mensagem de erro.
 */

package if_else;

import java.util.Scanner;

public class questao07 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		// Entrada dos pontos
		System.out.println("Informe o valor de x1:");
		double x1 = s.nextDouble();
		
		System.out.println("Informe o valor de y1:");
		double y1 = s.nextDouble();
		
		System.out.println("Informe o valor de x2:");
		double x2 = s.nextDouble();

		System.out.println("Informe o valor de y2:");
		double y2 = s.nextDouble();
		
		// Validação simples
		if (x1 > x2) {
			System.out.println("Valores inválidos");
			
		} else {
			
			// Cálculo da distância entre os pontos
			double distancia = Math.sqrt(
				Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)
			);
			
			System.out.println("Distância entre os pontos: " + distancia);
		}
	}
}
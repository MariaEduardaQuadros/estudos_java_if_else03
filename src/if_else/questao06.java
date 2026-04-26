/*
 * ENUNCIADO:
 * Desenvolva um programa em Java que leia as medidas de um triângulo:
 * cateto 1, cateto 2 e hipotenusa.
 * 
 * O programa deve verificar se o triângulo é retângulo, utilizando o Teorema de Pitágoras:
 * 
 * hipotenusa² = cateto1² + cateto2²
 * 
 * Se a igualdade for verdadeira, o triângulo é retângulo.
 * Caso contrário, não é um triângulo retângulo.
 */

package if_else;

import java.util.Scanner;

public class questao06 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		
		// Entrada dos catetos e hipotenusa
		System.out.println("Digite a medida do cateto 1:");
		int c1 = s.nextInt();
		
		System.out.println("Digite a medida do cateto 2:");
		int c2 = s.nextInt();
		
		System.out.println("Digite a medida da hipotenusa:");
		int hip = s.nextInt();
		
		// Cálculo das potências
		int hipQuadrado = hip * hip;
		int catetosQuadrado = (c1 * c1) + (c2 * c2);
		
		// Verificação do triângulo retângulo
		if (hipQuadrado == catetosQuadrado) {
			System.out.println("É um triângulo retângulo");
		} else {
			System.out.println("Não é um triângulo retângulo");
		}
	}
}
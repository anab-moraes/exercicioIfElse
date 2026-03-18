package aulaExercicio;

import java.util.Scanner;

public class Triangulo {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double lado1, lado2, lado3;
		
		System.out.println("Qual o valor do primeiro lado do triângulo?");
		lado1 = ler.nextDouble();
		
		System.out.println("Qual o valor do segundo lado do triângulo?");
		lado2 = ler.nextDouble();
		
		System.out.println("Qual o valor do terceiro lado do triângulo?");
		lado3 = ler.nextDouble();
		
	
		
		if (lado1 == lado2 && lado2 == lado3) {
			System.out.println("O seu triângulo é equilatero");
	
		}
		
		else if (lado1 == lado2 || lado2 == lado3 || lado1 == lado3) {
			System.out.println("Seu triângulo é isoceles");
		}
		
		else {
			System.out.println("Seu triângulo é escaleno");
		}
ler.close();
	}

}

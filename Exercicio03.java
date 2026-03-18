package aulaExercicio;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double numero;
		
		System.out.println("Qual o seu número?");
		numero = ler.nextDouble();
		
	
		if (numero%2 == 0) {
			System.out.println("Seu número é par");
		}
		else {
			System.out.println("Seu número é impar");
		}
		
		
		
		ler.close();
	}

}

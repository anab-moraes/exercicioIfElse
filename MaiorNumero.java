package aulaExercicio;

import java.util.Scanner;

public class MaiorNumero {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		double numero1, numero2, numero3;
		
		System.out.println("Qual é o primeiro valor?");
		numero1 = ler.nextDouble();
		
		System.out.println("Qual o segundo valor?");
		numero2 = ler.nextDouble();
		
		System.out.println("Qual o terceiro valor?");
		numero3 = ler.nextDouble();
		
		if (numero1 > numero2 && numero1 > numero3) {
			System.out.println("O número " + numero1 + " é o maior");
		}
		else if (numero2>numero1 && numero2>numero3) {
			System.out.println("O número " + numero2 + " é o maior");
		}
		else {
			System.out.println("O número " + numero3 + " é o maior");
		}
		
		ler.close();
	}

}

package aulaExercicio;

import java.util.Scanner;

public class CaixaEletronico {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		final long cpf = 1234567891, senha = 1020;
		double saldo = 10000000, saque;
		long cpfUser, senhaUser;
		String escolha;
		
		System.out.println("Para fazer um saque informe primeiro o seu CPF:");
		cpfUser = ler.nextLong();
		//cpf
		if (cpf == cpfUser) {
			System.out.println("Perfeito, agora informe sua senha: ");
			senhaUser = ler.nextLong();
		//procedimento
			if (senha == senhaUser) {
				System.out.println("Login feito com sucesso! Você quer fazer um saque?");
				escolha = ler.next();
				if (escolha.equals("Não")) {
					System.out.println("Perfeito! Então o procedimento já foi realizado");
				}
		
				
				else {
					System.out.println("Você tem um saldo de: " + saldo + " qual vai ser o valor do saque?");
					saque = ler.nextDouble();
					if (saque<=saldo) {
						double total = saldo - saque;
						System.out.println("Perfeito! Você fez um saque de " + saque + " reais e seu saldo atual é de: " + total);
					}
				}
			}
		
				
			else {
				System.out.println("A senha é inválida, por favor recomeçe o procedimento");
					
				}
		}
		else {
			System.out.println("O CPF é inválido, por favor recomeçe o procedimento");
				}
		ler.close();
		
			}
}

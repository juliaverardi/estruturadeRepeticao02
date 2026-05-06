package estruturadeRepetição02;

import java.util.Scanner;

public class Atividade05 {

	public static void main(String[] args) {
		int i = 0, soma = 0;
		
		Scanner ler = new Scanner(System.in);
		
		while (i <= 10) {
			System.out.println("Digite um numero: ");
			int numero = ler.nextInt();
			
			soma += numero;
			i ++;
		}
		
		System.out.println("A soma dos numeros é: " +soma);
		
		ler.close();
	}
}
		
	
	
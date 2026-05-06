package estruturadeRepetição02;

import java.util.Scanner;

public class Atividade03 {

	public static void main(String[] args) {
		java.util.Scanner ler = new Scanner(System.in);
		int i = 0;
		String nome;
		
		System.out.print("Digite seu nome: ");
		nome = ler.nextLine();
		
		while (i<=10) {
			System.out.println(nome);
			i++;
		} 
		
	}
	
}


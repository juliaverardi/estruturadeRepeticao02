package estruturadeRepetição02;

import java.util.Scanner;

public class Atividade06 {

	public static void main(String[] args) {
		
				int i = 0, numero, soma = 0;
				Scanner ler = new Scanner(System.in);
				
				System.out.println("Digite o nome: ");
				String nome = ler.next();
				
				System.out.println("Digite o numero: ");
				int  n = ler.nextInt();
				while (i <= n)
				{
					System.out.println(nome);
					i++;
				} 
				

			}

		}


	



package estruturadeRepetição02;

import java.util.Scanner;

public class Atividade04 {

	public static void main(String[] args) {
		int i = 0, idade, soma = 0;
		Scanner ler = new Scanner(System.in);

		while (i < 20) {
			System.out.println("Digite sua idade: ");
			idade = ler.nextInt();

			if (idade >= 18)
				soma++;
			i++;

		}
		System.out.println("Maiores são: " + soma);

	}

}

package estruturadeRepetição02;

import java.util.Scanner;

public class Desafio {

	public static void main(String[] args) {
		 Scanner ler = new Scanner(System.in);

	        char[] gabarito = {'A','B','C','D','E','E','D','C','B','A'};

	        int totalAlunos = 0;
	        int somaNotas = 0;

	        String continuar = "S";

	        while (continuar.equalsIgnoreCase("S")) {

	            int acertos = 0;

	            for (int i = 0; i < 10; i++) {
	                System.out.print("Resposta da questão " + (i+1) + ": ");
	                char resposta = ler.next().toUpperCase().charAt(0);

	                if (resposta == gabarito[i]) {
	                    acertos++;
	                }
	            }

	            System.out.println("Total de acertos: " + acertos);
	            System.out.println("Nota: " + acertos);

	            somaNotas += acertos;
	            totalAlunos++;

	            System.out.print("Outro aluno vai utilizar o sistema? (S/N): ");
	            continuar = ler.next();
	        }

	        double media = (double) somaNotas / totalAlunos;

	        System.out.println("\nTotal de alunos: " + totalAlunos);
	        System.out.println("Média da turma: " + media);

	        ler.close();

	}

}

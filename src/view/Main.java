package view;

import java.util.Scanner;

import controller.FilaController;
import fila.Fila;

public class Main {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Fila<String> fila = new Fila<String>();
		Fila<String> filaPrioritaria = new Fila<String>();
		FilaController control = new FilaController();
		int opcao = 0;
		
		do {
			System.out.println("Escolha uma opção: \n"
					+ "1 - Inserir senha prioritária\n"
					+ "2 - Inserir senha comum\n"
					+ "3 - Chamar paciente\n"
					+ "9 - Sair");
			opcao = ler.nextInt();
			switch(opcao) {
			case 1:
				System.out.println("Digite a senha: ");
				ler.nextLine();
				String senhaPrioritaria = ler.nextLine();
				control.inserir(filaPrioritaria, senhaPrioritaria);
				break;
			case 2:
				System.out.println("Digite a senha: ");
				ler.nextLine();
				String senhaComum = ler.nextLine();
				control.inserir(fila, senhaComum);
				break;
			case 3:
				System.out.println("Senha: " + control.chamar(fila, filaPrioritaria));
				break;
			case 9:
				break;
			
			}
		}while(opcao != 9);
		
	}

}

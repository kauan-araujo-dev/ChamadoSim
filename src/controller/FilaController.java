package controller;

import fila.Fila;

public class FilaController {
	private int quantidadePrioritaria = 0;
	
	public void inserir(Fila<String> fila, String senha) {
		
		fila.insert(senha);
		
	}
	
	public String chamar(Fila<String> fila, Fila<String> filaProprietario) {
		String chamada = "Não há pessoas para serem chamadas";
		
		if(quantidadePrioritaria < 3) {
			try {
				chamada = filaProprietario.remove();
			} catch (Exception e) {
				try {
					chamada = fila.remove();
				} catch (Exception e2) {
					
				}
			}
		}else {
			quantidadePrioritaria = 0;
			try {
				chamada = fila.remove();
			} catch (Exception e) {
				try {
					chamada = filaProprietario.remove();
				} catch (Exception e2) {
					
				}
			}
		}
		return chamada;
	}
}

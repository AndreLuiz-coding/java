// Explicação do código, o empurrãozinho deve ficar no final do laço de repetição por boa prática. 
// O print deve fica dentro do if, só para depois fechar a chave da condição.
// O empurrãozinho tem que ficar fora do if, mais dentro do while, ele serve para diminuir o valor de x.
// O while controla quantas vezes o programa vai repetir o bloco inteiro
// O if controla se o texto deve ser mostrado ou não naquela rodada específica.
// Andre luiz dos santos rodrigues 16/6/2026.

public class Exercicio2 {

	public static void main(String[] args) {
		int x = 5;
		
		while (x > 1) {  // O PORTÃO DE ENTRADA
			
			if (x < 3) {        // A CHECAGEM VIP

				System.out.println("Pequeno x!"); // Agora está DENTRO do if
			} // O if fecha aqui
			
			x = x - 1; // O empurrão fica aqui, fora do if e no fim do while
		} // O while fecha aqui

	}

}

		
			
		
		
	





// Nesse programa agora o empurrãozinho está dentro do if para diminuir o valor de x e voltar para o topo.
// Enquanto a condição for verdadeira e o while tambem for verdadeiro, o print final não aparece.
// O print final deve ficar fora do if mais dentro do while, ele vai aparecer na 3 rodada. 
// Andre luiz dos santos rodrigues 16/6/2026. 

public class Exercicio4 {

	public static void main(String[] args) {
		int x = 3;
		int y = 1; // Nossa segunda variável (a chave)
		
		while (x > 1) {
			
			if (y == 1) { // O if checa a variável Y
				System.out.println("O x vale: " + x);
				x = x - 1; // ⭐ O empurrãozinho do X está aqui dentro!
			}
			
		} // Fim do while
		System.out.println("Fim do programa!");
	}

}

	



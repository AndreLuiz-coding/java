// Andre luiz dos santos rodrigues 20/6/2026.

package capitulo2;

public class Jogador {
	int numero = 0; // Aqui fica guardado o palpite do jogador

    void chutar() {
        
    	// Inventa um número aleatório entre 0 e 9
    	
    	// Math.random() cria 0.45 -> vezes 10 vira 4.5 -> o (INT) corta o .5 e SOBRA o 4!
    	
    	numero = (int) (Math.random() * 10);   // O Math.random() é um comando pronto do Java que serve para gerar um número aleatório.
        
    	System.out.println("Estou chutando o número: " + numero);
    }
}



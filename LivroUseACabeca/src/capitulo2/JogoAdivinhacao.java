// Andre luiz dos santos rodrigues 20/6/2026.

package capitulo2;

public class JogoAdivinhacao {
	
	// O jogo cria três vagas para jogadores (três objetos)
    
	Jogador p1;
    Jogador p2;
    Jogador p3;

    void comecarJogo() {
        
    	// Criando os três jogadores de verdade na memória
        
    	p1 = new Jogador();
        p2 = new Jogador();
        p3 = new Jogador();

        // Variáveis para guardar os palpites de cada um
        
        int palpiteP1 = 0;
        int palpiteP2 = 0;
        int palpiteP3 = 0;

        // BOOLEAN: Variáveis tipo interruptor. Só guardam true (ligado) ou false (desligado).
       
        boolean p1Acertou = false;   // Começa em false porque ninguém chutou ainda
        boolean p2Acertou = false;
        boolean p3Acertou = false;

        // O jogo inventa o número secreto que os jogadores devem adivinhar
       
        int numeroAlvo = (int) (Math.random() * 10);  // Roda só UMA vez para definir o número secreto da rodada
        System.out.println("Pensei em um número entre 0 e 9...");

     // WHILE(TRUE): Loop Infinito! Não tem "empurrãozinho" (contador++) porque o jogo roda por ACONTECIMENTO (até alguém ganhar).
        
        while(true) {
            System.out.println("O número a ser adivinhado é " + numeroAlvo);

            // Manda cada jogador fazer o seu chute
           
            p1.chutar();   // Aqui dentro o Math.random() roda DE NOVO para o jogador criar um chute aleatório
            p2.chutar();
            p3.chutar();

            // Pega o número que cada jogador chutou
            
            palpiteP1 = p1.numero;
            System.out.println("O jogador um chutou: " + palpiteP1);
            
            palpiteP2 = p2.numero;
            System.out.println("O jogador dois chutou: " + palpiteP2);
            
            palpiteP3 = p3.numero;
            System.out.println("O jogador três chutou: " + palpiteP3);

            // Confere quem acertou o número alvo
            
            if (palpiteP1 == numeroAlvo) {    // Se o palpite for igual ao alvo, liga o interruptor para true (verdadeiro)
                p1Acertou = true;
            }
            if (palpiteP2 == numeroAlvo) {
                p2Acertou = true;
            }
            if (palpiteP3 == numeroAlvo) {
                p3Acertou = true;
            }

            // O SÍMBOLO || SIGNIFICA "OU": Basta UM jogador acertar (true) para o código entrar aqui dentro
            
            if (p1Acertou || p2Acertou || p3Acertou) {
                System.out.println("Temos um vencedor!");
                System.out.println("O jogador um acertou? " + p1Acertou);
                System.out.println("O jogador dois acertou? " + p2Acertou);
                System.out.println("O jogador três acertou? " + p3Acertou);
                System.out.println("Fim do jogo.");
                
                
                break; // <--- A SAÍDA DE EMERGÊNCIA!
            } 
                else {
                
            	// Se ninguém acertou, o loop continua e eles chutam de novo!
                
                	System.out.println("Ninguém acertou. Vamos tentar de novo!\n");
            }
        }
    }
}



// Andre luiz dos santos rodrigues 20/06/2026

package capitulo2;

public class CachorroTeste {

	public static void main(String[] args) {
		
		// Aqui o objeto nasce! 
        
		Cachorro meuCachorro = new Cachorro();
        
        // Aqui você muda as características dele
        
        meuCachorro.tamanho = 40;       // -> Você usa o ponto para acessar a característica (variável) do objeto e mudar o valor dela.
        meuCachorro.raca = "Labrador";
        
        // Aqui você manda o seu objeto fazer uma ação
        
        meuCachorro.latir();    // -> Você usa o ponto para apertar o botão de ação (método) e fazer o objeto trabalhar.
    }

}



// Andre luiz dos santos rodrigues 20/06/2026

package capitulo2;

public class FilmeTeste {

	public static void main(String[] args) {
		 
		// Criando o primeiro filme com o comando NEW
       
		Filme primeiro = new Filme();
        primeiro.titulo = "Foi com o estoque";
        primeiro.genero = "Trágico";
        primeiro.avaliacao = -2;
        
        primeiro.comece();

        // Criando o segundo filme (Outro objeto na memória!)
        
        Filme segundo = new Filme();
        segundo.titulo = "Perdidos no espaço";
        segundo.genero = "Comédia";
        segundo.avaliacao = 5;
        
        // Usando o PONTO (.) para dar a ordem de rodar o filme
        
        segundo.comece(); 

        // Criando o terceiro filme
        
        Filme terceiro = new Filme();
        terceiro.titulo = "Clube de Bytes";
        terceiro.genero = "Trágico, mas edificante";
        terceiro.avaliacao = 127;
        
        terceiro.comece();
    }
}

	



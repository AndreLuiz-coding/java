// Andre luiz dos santos rodrigues 20/06/2026

package capitulo2;

public class Filme {
	 String titulo;
	 String genero;
	 int avaliacao;

	    // Método (o que o filme faz)
	    
	 void comece() {
	        
		 // O print fica guardado aqui dentro do método!
		 // Colando o título, o gênero e a avaliação (número) na mesma frase!
		 // O (-) e o ([]) e o (:) são apenas enfeites igual o espaços.
		 // Aqui as aspas são indispensavel. 
	     
		 System.out.println("Reproduzindo o filme: " + titulo + "[genero: " + genero + "] - avaliacao: " + avaliacao);
	    }

}

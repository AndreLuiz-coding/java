// Andre luiz dos santos rodrigues 20/6/2026.

package capitulo3;

/*
   ==================================================================
   💵 NÚMEROS COM VÍRGULA: FLOAT vs DOUBLE
   ==================================================================
   
   No Java, o separador de casas decimais é o PONTO (.) e não a vírgula (,).
   Temos dois copos para guardar números quebrados:
   
   - TIPO float (Copo menor): Ocupa 32 bits. 
     ⚠️ EXIGE a letra 'F' no final do número para o Eclipse não dar erro.
     
   - TIPO double (Caneca maior): Ocupa 64 bits.
     É o PADRÃO do Java. Não precisa de letra nenhuma no final.
     É o mais usado no mundo profissional para salários, preços e médias.
   
*/
public class TesteFlutuantes {
    public static void main(String[] args) {
        
        // Exemplo com FLOAT (precisa do F no final)
        
    	float notaTrabalho = 8.5F;
        
        // Exemplo com DOUBLE (não precisa de nada no final)
        
    	double notaProva = 9.2;
        
        // Calculando a média usando os dois tipos juntos
        
    	double mediaFinal = (notaTrabalho + notaProva) / 2;
        
        System.out.println("Nota do Trabalho: " + notaTrabalho);
        System.out.println("Nota da Prova: " + notaProva);
        System.out.println("A media final deu: " + mediaFinal);
        
    }
}



	



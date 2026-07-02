// Andre luiz dos santos rodrigues 20/6/2026.

package capitulo2;

public class BateriaTeste {

	public static void main(String[] args) {
		
		// Criamos UMA bateria que já vem com prato e caixa dentro dela
		// REGRA DO NEW: Só usamos o 'new' para classes que EXISTEM (que nós criamos ou que vêm no Java).
        // Variáveis simples (como int ou boolean) não são classes, por isso não usam o 'new'.
		
		Bateria b = new Bateria();
		
		// 1ª Condicional: Toca a caixa se ela estiver ligada
		
		if (b.caixa == true) {
			b.tocarCaixa();
		}	
		
		// Desligamos a caixa apenas para testar
		
		b.caixa = false;
		
		// 2ª Condicional (O que você descobriu!): Toca o prato se ele estiver ligado
		
		if (b.prato == true) {
            b.tocarPrato();
		}    
        
	}
	
}

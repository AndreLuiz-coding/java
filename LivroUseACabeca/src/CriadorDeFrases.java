// Andre luiz dos santos rodrigues 15/6/2026

public class CriadorDeFrases {

    public static void main(String[] args) {
        
        // 1. As listas de palavras
        
    	String[] listaUm = {"24/7", "multi-camadas", "arquitetura web"};
        String[] listaDois = {"orientado a objetos", "compartilhado", "focado"};
        String[] listaTres = {"processo", "ponto de virada", "portal"};

       
        // 2. Conta quantas palavras tem em cada lista
        
        int tamanhoUm = listaUm.length;
        int tamanhoDois = listaDois.length;
        int tamanhoTres = listaTres.length;

        // 3. Gera três números aleatórios
        
        int rand1 = (int) (Math.random() * tamanhoUm);
        int rand2 = (int) (Math.random() * tamanhoDois);
        int rand3 = (int) (Math.random() * tamanhoTres);

        // 4. Monta a frase misturando as palavras
        
        String frase = listaUm[rand1] + " " + listaDois[rand2] + " " + listaTres[rand3];

        // 5. Mostra a frase na tela
        
        System.out.println("Precisamos de um(a) " + frase);
    }
}

		

	



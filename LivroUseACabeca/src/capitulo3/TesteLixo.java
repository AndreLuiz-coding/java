// Andre luiz dos santos rodrigues 20/6/2026.

// POR FAVOR NÃO DAR PLAY NESSE PROGRAMA!!!!! É APENAS UM MANUAL EXPLICATIVO. 

package capitulo3;

/*
   ==================================================================
   ⛰️ TESTANDO O COLLECTIBLE HEAP E O GARBAGE COLLECTOR
   ==================================================================
   
   O Java tem um limpador automático chamado Garbage Collector.
   Ele limpa o 'Heap' (a memória) apagando objetos abandonados.
   
   Para abandonar um objeto, nós mudamos o controle remoto dele 
   para 'null' (que significa vazio/nenhum). 
   Sem nenhum controle apontando para o objeto, ele vira lixo na hora!
   
*/
public class TesteLixo {
    public static void main(String[] args) {
        
        // 1. Criamos a coleira (controle remoto) chamada 'conta'
        // 2. O comando NEW cria o objeto real no Heap de memória
        ContaBancaria conta = new ContaBancaria();
        
        // Mudamos os dados do objeto normalmente usando o ponto (.)
        conta.dono = "João da UCS";
        conta.saldo = 500.00;
        
        System.out.println("A conta do " + conta.dono + " está viva na memória.");
        
        // ==========================================================
        // 💣 HORA DE JOGAR NO LIXO!
        // ==========================================================
        
        // Desconectamos o controle remoto. 'conta' agora não aponta para nada!
        conta = null; 
        
        // O objeto do "João da UCS" ficou abandonado e flutuando sozinho no Heap.
        // Ele virou oficialmente LIXO e o Garbage Collector vai passar para apagá-lo!
        
        System.out.println("O controle remoto foi desligado (vale null).");
        
        // ⚠️ ATENÇÃO: Se você tentar usar o objeto agora, o programa dá erro!
        // Descomente a linha abaixo tirando as duas barras se quiser ver o erro na tela:
        // System.out.println(conta.dono); // Dá o erro: NullPointerException
    }
}

// Criamos uma classe simples aqui embaixo apenas para servir de modelo
class ContaBancaria {
    String dono;
    double saldo;
}

// POR FAVOR NÃO DAR PLAY NESSE PROGRAMA!!!!! É APENAS UM MANUAL EXPLICATIVO. 



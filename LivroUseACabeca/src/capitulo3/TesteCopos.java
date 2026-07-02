package capitulo3;

/*
   ==================================================================
   🥤 DIFERENÇA DE VALORES: INT vs LONG
   ==================================================================
   
   O 'int' e o 'long' são dois TIPOS de variáveis para números inteiros.
   A diferença entre eles é o TAMANHO do copo na memória:
   
   - TIPO int (Copo de Requeijão): Ocupa 32 bits de memória.
     Guarda números de -2 bilhões até +2 bilhões. É o padrão do Java.
     
   - TIPO long (Caneca Gigante): Ocupa 64 bits de memória (o dobro!).
     Guarda números imensos, na casa dos quintilhões (como a população mundial).
     
   ⚠️ A REGRA DO 'L': O Java acha que todo número digitado é 'int'. 
   Se o número passar de 2 bilhões, você PRECISA colocar a letra 'L' 
   no final do número para avisar ao Java que o copo usado é o grande.
   
   
   ==================================================================
   🌍 CURIOSIDADE DO MUNDO REAL: QUANDO USAR O LONG?
   ==================================================================
   
   No dia a dia comum, o 'long' NÃO é usado constantemente. Usamos o 'int'
   para quase tudo porque a maioria das coisas não passa de 2 bilhões.
   
   O 'long' vira o rei do desenvolvimento em 3 situações específicas:
   
   1. 🕒 CONTROLE DE DATAS: O computador conta o tempo em milissegundos.
      Esse número cresce tão rápido que estoura o 'int' em poucos dias.
      O Java usa 'long' para gerenciar relógios, datas e prazos.
      
   2. 🗄️ BANCO DE DADOS GIGANTES: Empresas como Instagram ou YouTube usam
      o 'long' para gerar o código de identificação (ID) de cada post ou vídeo.
      Isso garante que eles possam ter quintilhões de arquivos salvos.
      
   3. 💾 ARQUIVOS PESADOS: Para calcular o tamanho de arquivos maiores 
      que 2 Gigabytes (2 GB), o Java precisa usar o 'long'.
   
*/
public class TesteCopos {
    public static void main(String[] args) {
        
        // Criamos uma caneca gigante (long) usando o L no final
        long numeroGrande = 500L; 
        
        // Criamos um copinho de requeijão (int)
        int numeroMedio;
        
        // TRUQUE DO CASTING: (int) força o valor grande a entrar no copo menor
        numeroMedio = (int) numeroGrande; 
        System.out.println("O valor dentro do copo medio é: " + numeroMedio);
        
        // ----------------------------------------------------
        // EXEMPLO DE NÚMERO QUE ESTOURA O COPO:
        
        long numeroGigante = 3000000000L; // 3 bilhões precisa do 'L' para não dar erro!
        int copoEstourado;
        
        // Forçando os 3 bilhões a entrarem no int (que só aguenta até 2 bilhões)
        copoEstourado = (int) numeroGigante;
        
        // O valor vai transbordar e o Java vai mostrar um número maluco na tela:
        System.out.println("O valor estourou e virou isso: " + copoEstourado);
        
     // ----------------------------------------------------
        // COMANDO DE CONSULTA: Mostra o limite do int sem fazer conta!
        System.out.println("O limite maximo do int é: " + Integer.MAX_VALUE);
        System.out.println("O limite maximo do long é: " + Long.MAX_VALUE);
    }
}

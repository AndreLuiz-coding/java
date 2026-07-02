// Andre luiz dos santos rodrigues 15/6/2026

public class Embaralhador {

    public static void main(String[] args) {
        int x = 3;
        
        while (x > 0) { // <--- Sem ponto e vírgula aqui
            
            if (x > 2) {
                System.out.print("A");
            } // <--- Fecha o IF do "a" aqui
            
            x = x - 1; // <--- O x diminui aqui para o loop funcionar!
            System.out.print("-");
            
            if (x == 2) { // <--- Sem ponto e vírgula aqui
                System.out.print("B C");
            } // <--- Fecha o IF do "b c"
            
            if (x == 1) { // <--- Sem ponto e vírgula aqui
                System.out.print("D");
                x = x - 1; // <--- O x vira 0 e faz o while terminar
            } // <--- Fecha o IF do "d"
            
        } // <--- Fecha o while
    } // <--- Fecha o main
} // <--- Fecha a classe

				
			     
				
			  
			   
		   
			
	    

     
  

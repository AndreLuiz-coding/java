// Andre luiz dos santos rodrigues 15/6/2026
public class Exercicio1 {

	public static void main(String[] args) {
		int x = 1;
		while (x < 10) {
			if (x > 3) {
				System.out.println("Grande x! o valor atual é: " + x);
			}
			x = x + 1; // <--- Essa linha salva o programa do loop infinito!
		
		}
		

	}

}

package dic07;

public class Fibonacci {
	int numero0 = 0;
	int numero1 = 1;
	
	public void mostraSequenza() {
		if (numero0 < 0 || numero1 < 1) {
			System.out.println("ERRORE: non sono ammessi numeri negativi!");
		} else {
			while (numero0 <= 100) {
				System.out.print(numero0 + " ");

                int somma = numero0 + numero1;
                numero0 = numero1;
                numero1 = somma;
			}
		}
	}
}

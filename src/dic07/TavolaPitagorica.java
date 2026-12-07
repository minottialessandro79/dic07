package dic07;

public class TavolaPitagorica {

	public static void main(String[] args) {
		int inizio = 1;
        int fine = 10;

        if (inizio < 1 || fine < 1) {
            System.out.println("ERRORE: non puoi inserire numeri inferiori a 1!");
        } else {

            for (int i = inizio; i <= fine; i++) {

                for (int j = inizio; j <= fine; j++) {

                    int risultato = i * j;

                    if (risultato < 10) {
                        System.out.print("  " + risultato + " ");
                    } else if (risultato < 100) {
                        System.out.print(" " + risultato + " ");
                    } else {
                        System.out.print(risultato + " ");
                    }
                }

                System.out.println();
            }
        }
    }
}
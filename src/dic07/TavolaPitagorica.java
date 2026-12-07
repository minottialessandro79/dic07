package dic07;

public class TavolaPitagorica {

	public static void main(String[] args) {
		int inizio = 1;
        int fine = 10;

        if (inizio < 1 || fine < 1) {
            System.out.println("ERRORE: non puoi inserire numeri negativi o inferiori a 1!");
        } else {

            for (int i = inizio; i <= fine; i++) {

                for (int j = inizio; j <= fine; j++) {
                    System.out.print((i * j) + "\t");
                }

                System.out.println();
            }
        }
    }
}
package dic07;

import java.util.ArrayList;
import java.util.Scanner;

public class GestioneNomi {
	ArrayList<String> nomi = new ArrayList<>();
	
	public void inserisciNomi() {
		Scanner input = new Scanner(System.in);
        String nome;
        
        System.out.println("Inserisci i nomi (digita 'stop' per terminare): ");
        while (true) {
            System.out.print("Nome: ");
            nome = input.nextLine();

            if (nome.equals("stop")) {
                break;
            }
            nomi.add(nome);
        }
    }
	
	public void stampaNomi() {
		System.out.println("\nElenco dei nomi inseriti:");

		for (int i = 0; i < nomi.size(); i++) {
	        System.out.println(nomi.get(i));
	    }
		
	}
}


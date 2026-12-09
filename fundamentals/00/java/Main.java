import static utils.Mylib.*;

public class Main {

	public static void main(String[] args) {

		final String VERDE = "\033[32m";
		final String RESET = "\033[0m"; 

		assert ftCountPlaceholders("Ciao %s!") == 1;
		assert ftCountPlaceholders("Nome: %s, Eta: %d, Hex: %x") == 3;
		assert ftCountPlaceholders("Sconto 50%% su %s") == 1;
		assert ftCountPlaceholders("Nessun segnaposto") == 0;
		assert ftCountPlaceholders("Errore finale %") == -1;
		assert ftCountPlaceholders(null) == -1;

		System.out.println("Ex00:"+VERDE+ "OK [100/100]"+RESET);
	}

}

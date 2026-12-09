import	static utils.Mylib.*; 

public class Main {

	public static void main(String[] args) {

		String arg = args[0];
		debug("--- Test ----");
		
		debug(arg + " = " + ftCensorVowels(arg));

		assert ftCensorVowels("Vigo").equals("V*g*");
		debug("Vigo = " + ftCensorVowels("Vigo"));

		assert ftCensorVowels("AEIOUaeiou").equals("**********");
		debug("AEIOUaeiou = "+ ftCensorVowels("AEIOUaeiou"));

		assert ftCensorVowels("42").equals("42");
		debug("42 = " + ftCensorVowels("42"));

		assert ftCensorVowels("").equals("");
		debug("\" \" = " + ftCensorVowels(""));

		assert ftCensorVowels(null).equals("");
		debug("null " + ftCensorVowels(null));

		System.out.println("\033[32mEx01: OK [100/100]\033[0m");
	}

}

package utils;

public class Mylib
{
	public static String ftCensorVowels(String str)
	{
		//debug(str);
		if (str == null)
			return  ("");
		if(check(str))	
		{
			return (buildString(str));
		}
		return (str);
	}
	
	private static	boolean check(String str)
	{

		int i = 0;
		int len = str.length();
		while(i < len)	
		{
			if(checkChar(str.charAt(i)))
				return (true);
			i++;
		}
		return (false);
	} 

	private static boolean checkChar(char ch)
	{
		return 
		(
				switch(ch)	
				{
					case  'a', 'e' , 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U' -> true;
					default -> false;
				}	
		);
	}

	private static String buildString(String str)
	{
		StringBuilder sb =	new StringBuilder();	
		int i = 0;
		int len = str.length();
		while(i < len)
		{
			if( checkChar( str.charAt(i) ) )	
				sb.append('*');
			else
				sb.append(str.charAt(i));
			i++;		
		}
		return (sb.toString());
	}

	public static void debug(String str)
	{
		System.out.print(str + "\n");
	}
	
}

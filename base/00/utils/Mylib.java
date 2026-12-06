package utils;

public class Mylib {
	public static int ftCountPlaceholders(String fmt){
		
		int i = 0;
		int count = 0;

		if (fmt == null)
			return (-1);

		int len = fmt.length();	

		while (i < len){
//			print( "fmt.charAt(i) == "+ fmt.charAt(i) );	
//			print( "i == "+ i );	
//			print( "len == "+ len );	
//			print( "count == "+ count );	
			if ( (i+1) != len)
			{
				if ( check(fmt.charAt(i), fmt.charAt(i+1)) )	
					count++;
			}
			else if ( fmt.charAt(i) == '%' && ((i+1) == len))
				return (-1);
			i++;
		}
		return (count);
	}

	private static boolean check(char x, char y){

		if (x != '%')
			return (false);
		return (
				switch (y)
				{
					case 's', 'd', 'x', 'c', 'f' -> true; 	
					default -> false;	
				}
			);
	}

	private static void print(Object msg){
		System.out.print(msg+"\n");
	}
}


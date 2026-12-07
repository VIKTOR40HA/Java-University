package recursion;

public class reverse_a_string {
static String reversed = "";
	static String reverse(String text)
	{
		
		if(text.length()<=1)
		{
			return text;
		}
		else
		{
			return reverse(text.substring(1)) + text.charAt(0);
		}
		
	
	}
	public static void main(String[] args) { 
		
		String text = "123456";
			System.out.println(reverse(text));
		
		

	}

}

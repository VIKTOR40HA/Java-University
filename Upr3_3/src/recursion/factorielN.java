package recursion;

public class factorielN {
static int sum = 1;
	static int factoriel(int number)
	{
		if (number ==1) {
			return sum;
		}
		else {
			sum*=number;
			number--;
			factoriel(number);
		}
			
		
		return sum;
	}

	public static void main(String[] args) { 
	
		int n = 4;
		System.out.println(factoriel(n));
		
		

	}
}

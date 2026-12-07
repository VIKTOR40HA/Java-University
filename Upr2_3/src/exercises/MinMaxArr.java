package exercises;

public class MinMaxArr {

	public static void main(String[] args) {
	
	int n = 5;
	int[] array = {10,30,0,-2,30};
	int smallest = Integer.MAX_VALUE;
	int biggest = Integer.MIN_VALUE;
	
	for (int i =0;i<n;i++) {
		int current_element = array[i];
		
		if (current_element <= smallest)
		{
			smallest = current_element;
		}
		
		if (current_element >= biggest)
		{
			biggest = current_element;
		}
	}
	
	
	System.out.println("Smallest: " + smallest);
	System.out.println("Biggest: " + biggest);
	}
}

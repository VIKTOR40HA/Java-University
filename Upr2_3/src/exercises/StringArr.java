package exercises;

public class StringArr {

	public static void main(String[] args) {
		String[] arr = {"12","1234", "123456","2"};
		String biggest_symobol ="";
		
		for(int  i =0;i<arr.length;i++) {
			int length = arr[i].length();
			int biggest_length = biggest_symobol.length();
			if(length >= biggest_length )
			{
				biggest_symobol =arr[i];
			}
		}
		System.out.println("Biggest symbol: " + biggest_symobol);
		int biggest_length = biggest_symobol.length();
		for(int i =biggest_length -1 ; i >=0;i--) {
			System.out.print(biggest_symobol.charAt(i));
			
		}
	}

}

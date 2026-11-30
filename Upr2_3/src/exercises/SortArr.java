package exercises;

public class SortArr {

	public static void main(String[] args) {
		
		int[] array = {10,20,-8,0,100};

		int pom;
	for(int i =0;i<array.length;i++ ) {
		for(int j = i;j<array.length;j++) {
			if(array[i]<array[j]) {
				pom = array[i];
				array[i] = array[j];
				array[j] = pom;
			}
		}
		System.out.println(array[i]+ " ");
	}
	

	}
}


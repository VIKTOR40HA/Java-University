import java.util.Scanner;

import javax.swing.JOptionPane;

public class PrintWord {

	public static void main(String[] args) {
		
		int kurs;
		
		/*Scanner vhod = new Scanner(System.in);
		System.out.print("Kypc: ");
		kurs = vhod.nextInt();*/
		
		kurs = Integer.parseInt(JOptionPane.showInputDialog("Kypc"));
		
		
				
		System.out.println("SI");
		System.out.println(kurs +" kurs");
		System.out.println("redovno");
	}
	
}
